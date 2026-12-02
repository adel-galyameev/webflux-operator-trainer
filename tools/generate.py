"""Maintainer tool. Generates catalog/tests/solutions; never overwrites student files."""
from pathlib import Path
import json, re
ROOT=Path(__file__).resolve().parent.parent
SPECS=[]
def add(t,n,body,expected,task,err='java.lang.IllegalStateException',cancel=False):
    assert len(expected)==3,(t,n)
    SPECS.append(dict(type=t,name=n,body=body,expected=expected,task=task,error=err,cancel=cancel))
def both(n,chain,m,f,task,err='java.lang.IllegalStateException'):
    for t,e in [('Mono',m),('Flux',f)]: add(t,n,'return source.'+chain+';',e,task,err)
M=[['2'],[],['-1']]; F=[['1','2','3'],[],['-1','0','2','2']]
for n,chain,task in [
 ('map','map(x -> x * 10)','Умножьте каждое значение на 10.'),
 ('mapNotNull','mapNotNull(x -> x > 0 ? x * 10 : null)','Умножьте положительные значения на 10; остальные превратите в null и исключите.'),
 ('filter','filter(x -> x > 0)','Оставьте только положительные значения.'),
 ('filterWhen','filterWhen(x -> Mono.just(x > 0))','Проверьте положительность через асинхронный Mono<Boolean>.'),
 ('cast','cast(Number.class)','Приведите элементы к Number.'),
 ('ofType','ofType(Integer.class)','Оставьте элементы типа Integer.'),
 ('hide','hide()','Скройте конкретный тип источника, сохранив сигналы.'),
 ('checkpoint','checkpoint("training-checkpoint")','Добавьте именованную точку диагностики training-checkpoint.'),
 ('log','log("trainer", java.util.logging.Level.FINE)','Добавьте журналирование сигналов на уровне FINE.'),
 ('name','name("orders")','Назовите последовательность orders.'),
 ('tag','tag("module", "training")','Добавьте метку module=training.'),
 ('metrics','metrics()','Примените устаревший metrics: исследуйте замену через tap и reactor-core-micrometer.'),
 ('onTerminateDetach','onTerminateDetach()','Отсоедините ссылки на подписчика и источник после завершения.'),
 ('contextCapture','contextCapture()','Добавьте захват ThreadLocal-контекста при подписке; без context-propagation это no-op.'),
 ('publishOn','publishOn(Schedulers.parallel())','Перенесите обработку downstream на parallel scheduler.'),
 ('subscribeOn','subscribeOn(Schedulers.boundedElastic())','Перенесите подписку на boundedElastic scheduler.'),
 ('cancelOn','cancelOn(Schedulers.parallel())','Назначьте scheduler для обработки отмены.'),
 ('cache','cache()','Кэшируйте сигналы для повторных подписок.'),
 ('share','share()','Разделите источник между подписчиками.'),
 ('onErrorStop','onErrorStop()','Установите STOP-режим обработки ошибок.'),
 ('retry','retry(2)','Повторите подписку максимум два раза при ошибке.'),
 ('retryWhen','retryWhen(Retry.max(2).onRetryExhaustedThrow((s, r) -> r.failure()))','Настройте две повторные попытки через Retry; верните исходную ошибку после исчерпания.'),
 ('delaySubscription','delaySubscription(Duration.ofSeconds(1))','Отложите подписку на одну секунду.'),
 ('delayUntil','delayUntil(x -> Mono.delay(Duration.ofMillis(100)))','Отложите выдачу каждого значения до завершения связанного Mono.'),
 ('timeout','timeout(Duration.ofSeconds(2))','Ограничьте ожидание следующего сигнала двумя секундами.'),
 ('transform','transform(p -> p.map(x -> x * 10))','Примените переиспользуемое преобразование умножения на 10.'),
 ('transformDeferred','transformDeferred(p -> p.map(x -> x * 10))','Создавайте преобразование умножения на 10 отдельно для каждой подписки.'),
 ('transformDeferredContextual','transformDeferredContextual((p, ctx) -> p.map(x -> x * ctx.<Integer>get("factor"))).contextWrite(Context.of("factor", 10))','Получите множитель 10 из Context и примените его при подписке.'),
 ('contextWrite','flatMap(x -> Mono.deferContextual(ctx -> Mono.just(x * ctx.<Integer>get("factor")))).contextWrite(Context.of("factor", 10))','Передайте factor=10 через Context в асинхронное преобразование.'),
]:
    m,f=M,F
    if n in ['map','transform','transformDeferred','transformDeferredContextual','contextWrite']: m,f=[['20'],[],['-10']],[['10','20','30'],[],['-10','0','20','20']]
    if n=='mapNotNull': m,f=[['20'],[],[]],[['10','20','30'],[],['20','20']]
    if n in ['filter','filterWhen']: m,f=[['2'],[],[]],[['1','2','3'],[],['2','2']]
    both(n,chain,m,f,task)
both('flatMap','flatMap(x -> Mono.just(x * 10))',[['20'],[],['-10']],[['10','20','30'],[],['-10','0','20','20']],'Для каждого элемента вызовите асинхронное умножение на 10 и разверните результат.')
both('defaultIfEmpty','defaultIfEmpty(99)',[['2'],['99'],['-1']],[['1','2','3'],['99'],['-1','0','2','2']],'Если источник пустой, верните 99.')
both('switchIfEmpty','switchIfEmpty(Mono.just(99))',[['2'],['99'],['-1']],[['1','2','3'],['99'],['-1','0','2','2']],'Переключитесь на резервный Mono.just(99), только если источник пуст.')
both('onErrorComplete','onErrorComplete()',M,F,'Преобразуйте ошибку источника в успешное завершение.',err=None)
both('onErrorReturn','onErrorReturn(99)',M,F,'При ошибке выдайте 99.',err=['99'])
both('onErrorResume','onErrorResume(e -> Mono.just(99))',M,F,'При ошибке подпишитесь на резервный Mono.just(99).',err=['99'])
both('onErrorMap','onErrorMap(e -> new IllegalArgumentException("mapped", e))',M,F,'Преобразуйте ошибку в IllegalArgumentException с сообщением mapped.',err='java.lang.IllegalArgumentException')
both('onErrorContinue','map(x -> { if (x == 2) throw new IllegalArgumentException("bad item"); return x; }).onErrorContinue((e, x) -> {})',[[],[],['-1']],[['1','3'],[],['-1','0']],'Пропустите элементы 2, вызвавшие ошибку в map, и продолжите обработку остальных.')
both('handle','<Integer>handle((x, sink) -> { if (x > 0) sink.next(x * 10); })',[['20'],[],[]],[['10','20','30'],[],['20','20']],'Через handle выдайте положительные элементы, умноженные на 10.')
both('then','then(Mono.just(99))',[['99']]*3,[['99']]*3,'После успешного завершения источника выдайте 99.')
both('thenMany','thenMany(Flux.just(7, 8))',[['7','8']]*3,[['7','8']]*3,'После завершения источника выдайте Flux из 7 и 8.')
both('thenEmpty','thenEmpty(Mono.empty())',[[]]*3,[[]]*3,'Дождитесь источника и дополнительного Mono<Void>, не выдавая значений.')
both('concatWith','concatWith(Mono.just(9))',[['2','9'],['9'],['-1','9']],[['1','2','3','9'],['9'],['-1','0','2','2','9']],'Добавьте 9 после успешного завершения источника.')
both('mergeWith','mergeWith(Mono.just(9)).sort()',[['2','9'],['9'],['-1','9']],[['1','2','3','9'],['9'],['-1','0','2','2','9']],'Объедините источник с Mono.just(9) конкурентно; отсортируйте результат для проверки.')
both('zipWith','zipWith(Mono.just(10), Integer::sum)',[['12'],[],['9']],[['11'],[],['9']],'Соедините попарно источник с Mono.just(10), сложив значения.')
both('or','or('+ 'Mono.never()'+')',M,F,'Выберите первый сигнал между источником и Mono.never().')
both('materialize','materialize().map(s -> s.isOnNext() ? "next:" + s.get() : s.isOnError() ? "error:" + s.getThrowable().getMessage() : "complete")',[['next:2'],['complete'],['next:-1']],[['next:1','next:2','next:3','complete'],['complete'],['next:-1','next:0','next:2','next:2','complete']],'Превратите сигналы в данные: next:значение, complete или error:сообщение.',err=['error:boom'])
both('dematerialize','materialize().<Integer>dematerialize()',M,F,'Материализуйте и восстановите исходные сигналы через dematerialize.')
both('elapsed','elapsed().map(Tuple2::getT2)',M,F,'Добавьте время между сигналами, затем извлеките исходные значения из Tuple2.')
both('timestamp','timestamp().map(Tuple2::getT2)',M,F,'Добавьте время выдачи сигналов, затем извлеките исходные значения.')
both('timed','timed().map(Timed::get)',M,F,'Оберните значения в Timed и извлеките исходное значение.')
both('takeUntilOther','takeUntilOther(Mono.never())',M,F,'Принимайте значения до сигнала другого Publisher; здесь он никогда не сигнализирует.')
for t,E in [('Mono',M),('Flux',F)]:
    for n in ['doOnNext','doOnEach','doOnRequest','doOnSubscribe','doOnError','doOnTerminate','doAfterTerminate','doFinally','doFirst','doOnCancel','doOnDiscard']+(['doOnSuccess'] if t=='Mono' else ['doOnComplete']):
        hook={'doOnNext':'x -> events.incrementAndGet()', 'doOnEach':'s -> events.incrementAndGet()', 'doOnRequest':'n -> events.incrementAndGet()', 'doOnSubscribe':'s -> events.incrementAndGet()', 'doOnError':'e -> events.incrementAndGet()', 'doOnTerminate':'events::incrementAndGet', 'doAfterTerminate':'events::incrementAndGet', 'doFinally':'s -> events.incrementAndGet()', 'doFirst':'events::incrementAndGet', 'doOnCancel':'events::incrementAndGet', 'doOnDiscard':'Integer.class, x -> events.incrementAndGet()', 'doOnSuccess':'x -> events.incrementAndGet()', 'doOnComplete':'events::incrementAndGet'}[n]
        add(t,n,f'AtomicInteger events = input.events();\nreturn source.{n}({hook});',E,f'Добавьте {n}: увеличивайте input.events() при соответствующем событии. Значения не меняйте.')
    for n,body,task in [
        ('just',f'return {t}.just(7);','Создайте источник, выдающий 7.'),
        ('empty',f'return {t}.empty();','Создайте источник без элементов с успешным завершением.'),
        ('error',f'return {t}.error(new IllegalArgumentException("created"));','Создайте источник с IllegalArgumentException.'),
        ('never',f'return {t}.never();','Создайте источник без сигналов; тест отменит подписку.'),
        ('defer',f'return {t}.defer(() -> source);','Создавайте источник лениво при подписке.'),
        ('deferContextual',f'return {t}.deferContextual(ctx -> source.map(x -> x * ctx.<Integer>get("factor"))).contextWrite(Context.of("factor", 10));','Создайте источник с множителем 10, прочитанным из Context.'),
        ('from',f'return {t}.from(source);','Преобразуйте Publisher в реактивный тип.'),
        ('first',f'return {t}.first(source, {t}.never());','Изучите устаревший first: выберите первый сигнал; замена firstWithSignal.'),
        ('firstWithSignal',f'return {t}.firstWithSignal(source, {t}.never());','Выберите источник с первым сигналом, включая завершение и ошибку.'),
        ('firstWithValue',f'return {t}.firstWithValue(source, {t}.just(99));','Выберите первый источник, выдавший значение; пустоту и ошибку первого компенсирует 99.'),
        ('as','return source.as(p -> p.map(x -> x * 10));','Передайте последовательность функции преобразования через as.'),
        ('publish','return source.publish(p -> p.map(x -> x * 10));','Используйте источник внутри publish(Function) и умножьте элементы на 10.'),
        ('using',f'return {t}.using(() -> input.events(), resource -> source, AtomicInteger::incrementAndGet);','Создайте ресурс-счётчик, используйте source и увеличьте счётчик при освобождении.'),
        ('usingWhen',f'return {t}.usingWhen(Mono.just(input.events()), resource -> source, resource -> Mono.fromRunnable(resource::incrementAndGet));','Освободите ресурс асинхронно через usingWhen.'),
        ('subscribe', 'return Support.subscribe(source, false);','Подпишитесь вручную и перенаправьте сигналы в безопасный Flux.create; привяжите отмену.'),
        ('subscribeWith', 'return Support.subscribe(source, true);','Подпишитесь через BaseSubscriber и subscribeWith; перенаправьте сигналы и отмену.'),
        ('tap','return source.tap(() -> new DefaultSignalListener<Integer>() { @Override public void doOnNext(Integer value) { input.events().incrementAndGet(); } });','Подключите SignalListener, увеличивающий счётчик на каждом onNext.'),
        ('toString','return Mono.just(source.toString()).map(s -> !s.isBlank());','Получите диагностическое строковое представление источника и проверьте, что оно непустое.'),
    ]:
        exp=E; err='java.lang.IllegalStateException'; cancel=False
        if n=='just': exp=[['7']]*3; err=['7']
        if n=='empty': exp=[[]]*3; err=None
        if n=='error': exp=[{'error':'java.lang.IllegalArgumentException'}]*3;err='java.lang.IllegalArgumentException'
        if n=='never': exp=[[]]*3;err=None;cancel=True
        if n in ['deferContextual','as','publish']: exp=[['20'],[],['-10']] if t=='Mono' else [['10','20','30'],[],['-10','0','20','20']]
        if n=='firstWithValue': exp=[E[0],['99'],E[2]];err=['99']
        if n=='toString':exp=[['true']]*3;err=['true']
        add(t,n,body,exp,task,err,cancel)
    for n in ['expand','expandDeep']:
        exp=[['2','1','0'],[],['-1']] if t=='Mono' else ([['1','2','3','0','1','2','0','1','0'],[],['-1','0','2','2','1','1','0','0']] if n=='expand' else [['1','0','2','1','0','3','2','1','0'],[],['-1','0','2','1','0','2','1','0']])
        add(t,n,f'return source.{n}(x -> x > 0 ? Mono.just(x - 1) : Mono.empty());',exp,'Рекурсивно порождайте x-1 для положительных значений. Сравните обход в ширину expand и в глубину expandDeep.')
    for n,chain in [('repeat','repeat(1)'),('repeatWhen','repeatWhen(done -> done.take(1))')]:
        add(t,n,'return source.'+chain+';',[E[0]*2,[],E[2]*2],'После успешного завершения повторите источник один раз.')
# Mono-specific operators.
def mono(n,body,e,task,err='java.lang.IllegalStateException'): add('Mono',n,body,e,task,err)
mono('and','return source.and(Mono.just(9));',[[]]*3,'Дождитесь завершения обоих источников без выдачи значений.')
mono('block','return Mono.fromCallable(() -> source.block(Duration.ofSeconds(1)));',M,'На учебной границе синхронного кода получите значение через block с таймаутом. Не применять в HTTP event loop.')
mono('blockOptional','return Mono.fromCallable(() -> source.blockOptional(Duration.ofSeconds(1)).orElse(99));',[['2'],['99'],['-1']],'Получите Optional через blockOptional, замените пустоту на 99. Только синхронная граница.')
mono('cacheInvalidateIf','return source.cacheInvalidateIf(x -> x < 0);',[['2'],{'error':'java.util.NoSuchElementException'},['-1']],'Кэшируйте значение; инвалидируйте отрицательный кэш при следующей подписке. Пустой источник приводит к NoSuchElementException.')
mono('cacheInvalidateWhen','return source.cacheInvalidateWhen(x -> Mono.never());',[['2'],{'error':'java.util.NoSuchElementException'},['-1']],'Кэшируйте значение до сигнала триггера Mono.never(). Учтите особую семантику пустого источника.')
mono('create','return Mono.create(sink -> { if (input.failure()) sink.error(new IllegalStateException("boom")); else if (input.values().isEmpty()) sink.success(); else sink.success(input.values().getFirst()); });',M,'Адаптируйте callback API через Mono.create: значение, пустота или ошибка.')
mono('delay','return Mono.delay(Duration.ofSeconds(1));',[['0']]*3,'Через секунду выдайте 0L.',err=['0'])
mono('delayElement','return source.delayElement(Duration.ofSeconds(1));',M,'Отложите выдачу значения на секунду; пустоту и ошибку не задерживайте.')
mono('flatMapIterable','return source.flatMapIterable(x -> List.of(x, x * 10));',[['2','20'],[],['-1','-10']],'Разверните каждое значение в Iterable [x, x*10].')
mono('flatMapMany','return source.flatMapMany(x -> Flux.just(x, x * 10));',[['2','20'],[],['-1','-10']],'Преобразуйте Mono в Flux из исходного значения и значения, умноженного на 10.')
mono('flux','return source.flux();',M,'Преобразуйте Mono в Flux, сохранив сигналы.')
mono('fromCallable','return Mono.fromCallable(() -> input.valueOrNull());',M,'Создайте ленивый Mono из Callable; null должен означать пустоту.')
mono('fromSupplier','return Mono.fromSupplier(() -> input.valueOrNull());',M,'Создайте ленивый Mono из Supplier; null должен означать пустоту.')
mono('fromRunnable','return Mono.fromRunnable(() -> { input.valueOrNull(); input.events().incrementAndGet(); });',[[]]*3,'Выполните Runnable с побочным эффектом; значений быть не должно.')
mono('fromFuture','return Mono.fromFuture(() -> Support.future(input));',M,'Адаптируйте CompletableFuture; null означает пустоту, exceptional completion — ошибку.')
mono('fromCompletionStage','return Mono.fromCompletionStage(() -> Support.future(input));',M,'Адаптируйте CompletionStage лениво для каждой подписки.')
mono('fromDirect','return Mono.fromDirect(source);',M,'Адаптируйте заведомо одноэлементный Publisher без проверки cardinality.')
mono('hasElement','return source.hasElement();',[['true'],['false'],['true']],'Определите, выдал ли Mono значение.')
mono('ignoreElement','return source.ignoreElement();',[[]]*3,'Отбросьте значение, сохраните завершение или ошибку.')
mono('ignoreElements','return Mono.ignoreElements(source);',[[]]*3,'Создайте Mono завершения из Publisher, игнорируя элементы.')
mono('justOrEmpty','return Mono.justOrEmpty(input.valueOrNull());',M,'Создайте Mono из nullable значения; null означает пустоту.')
mono('repeatWhenEmpty','return source.repeatWhenEmpty(2, attempts -> attempts).onErrorResume(IllegalStateException.class, e -> "Exceeded maximum number of repeats".equals(e.getMessage()) ? Mono.just(99) : Mono.error(e));',[['2'],['99'],['-1']],'Повторите пустой Mono максимум два раза; исчерпание повторов замените на 99, исходную ошибку сохраните.')
mono('sequenceEqual','return Mono.sequenceEqual(source, Mono.just(2));',[['true'],['false'],['false']],'Сравните последовательность с Mono.just(2).')
mono('single','return source.single();',[['2'],{'error':'java.util.NoSuchElementException'},['-1']],'Потребуйте ровно одно значение; пустота — ошибка.')
mono('singleOptional','return source.singleOptional().map(x -> x.map(String::valueOf).orElse("empty"));',[['2'],['empty'],['-1']],'Оберните результат в Optional, отобразите пустоту строкой empty.')
mono('take','return source.take(Duration.ofSeconds(1));',M,'Завершите Mono без ошибки, если он не успеет выдать сигнал за секунду.')
mono('thenReturn','return source.thenReturn(99);',[['99']]*3,'После успешного завершения замените результат на 99.')
mono('toFuture','return Mono.fromFuture(source.toFuture());',M,'Преобразуйте Mono в CompletableFuture и обратно; сохраните сигналы.')
for n in ['when','whenDelayError']:
    mono(n,f'return Mono.{n}(source, Mono.just(9));',[[]]*3,'Дождитесь завершения источника и Mono.just(9), не выдавая значений. Для DelayError ошибка откладывается до завершения остальных.')
for n in ['zip','zipDelayError']:
    mono(n,f'return Mono.{n}(source, Mono.just(10)).map(t -> t.getT1() + t.getT2());',[['12'],[],['9']],'Соедините источник и Mono.just(10), сложите значения. Исследуйте поведение пустого источника.')
mono('zipWhen','return source.zipWhen(x -> Mono.just(x * 10), Integer::sum);',[['22'],[],['-11']],'Для значения x получите Mono(x*10), затем сложите оба результата.')

# Flux-specific operators.
def flux(n,body,e,task,err='java.lang.IllegalStateException'): add('Flux',n,body,e,task,err)
flux('all','return source.all(x -> x > 0);',[['true'],['true'],['false']],'Проверьте, что все элементы положительные. На пустоте результат true.')
flux('any','return source.any(x -> x < 0);',[['false'],['false'],['true']],'Проверьте наличие отрицательного элемента.')
flux('blockFirst','return Mono.fromCallable(() -> source.blockFirst(Duration.ofSeconds(1)));',[['1'],[],['-1']],'Получите первый элемент на синхронной границе; не вызывайте blockFirst в event loop.')
flux('blockLast','return Mono.fromCallable(() -> source.blockLast(Duration.ofSeconds(1)));',[['3'],[],['2']],'Получите последний элемент на синхронной границе.')
for n,chain,exp,task in [
 ('buffer','buffer(2)',[['[1, 2]','[3]'],[],['[-1, 0]','[2, 2]']],'Соберите элементы в списки по два.'),
 ('bufferTimeout','bufferTimeout(2, Duration.ofSeconds(1))',[['[1, 2]','[3]'],[],['[-1, 0]','[2, 2]']],'Собирайте по два элемента или выдавайте буфер через секунду.'),
 ('bufferUntil','bufferUntil(x -> x == 2)',[['[1, 2]','[3]'],[],['[-1, 0, 2]','[2]']],'Закрывайте буфер после каждого элемента 2, включая его.'),
 ('bufferUntilChanged','bufferUntilChanged()',[['[1]','[2]','[3]'],[],['[-1]','[0]','[2, 2]']],'Группируйте соседние одинаковые значения в буферы.'),
 ('bufferWhile','bufferWhile(x -> x > 0)',[['[1, 2, 3]'],[],['[2, 2]']],'Собирайте последовательные положительные элементы; разделители исключайте.'),
 ('bufferWhen','bufferWhen(Mono.just(1), x -> Mono.never())',[['[1, 2, 3]'],['[]'],['[-1, 0, 2, 2]']],'Откройте один буфер сразу, держите его до завершения источника.'),
 ('window','window(2).concatMap(p -> p.collectList())',[['[1, 2]','[3]'],[],['[-1, 0]','[2, 2]']],'Разбейте источник на окна по два элемента и соберите каждое окно.'),
 ('windowTimeout','windowTimeout(2, Duration.ofSeconds(1)).concatMap(p -> p.collectList())',[['[1, 2]','[3]'],['[]'],['[-1, 0]','[2, 2]','[]']],'Создавайте окно каждые два элемента или секунду; учитывайте пустое завершающее окно.'),
 ('windowUntil','windowUntil(x -> x == 2).concatMap(p -> p.collectList())',[['[1, 2]','[3]'],[],['[-1, 0, 2]','[2]']],'Закрывайте окно после элемента 2 и соберите каждое окно.'),
 ('windowUntilChanged','windowUntilChanged().concatMap(p -> p.collectList())',[['[1]','[2]','[3]'],[],['[-1]','[0]','[2, 2]']],'Создавайте новое окно при изменении соседнего значения.'),
 ('windowWhile','windowWhile(x -> x > 0).concatMap(p -> p.collectList())',[['[1, 2, 3]'],[],['[]','[]','[2, 2]']],'Создавайте окна положительных значений; изучите пустые окна на разделителях.'),
 ('windowWhen','windowWhen(Flux.concat(Mono.just(1), Mono.never()), x -> Mono.never()).concatMap(p -> p.collectList())',[['[1, 2, 3]'],['[]'],['[-1, 0, 2, 2]']],'Откройте одно окно сразу и держите до завершения источника.'),
 ('collect','collect(ArrayList<Integer>::new, List::add)',[['[1, 2, 3]'],['[]'],['[-1, 0, 2, 2]']],'Соберите элементы в ArrayList через supplier и accumulator.'),
 ('collectList','collectList()',[['[1, 2, 3]'],['[]'],['[-1, 0, 2, 2]']],'Соберите все элементы в список, включая пустой список.'),
 ('collectMap','collectMap(x -> Math.floorMod(x, 2))',[['{0=2, 1=3}'],['{}'],['{0=2, 1=-1}']],'Соберите карту: ключ — чётность, значение — последний элемент с таким ключом.'),
 ('collectMultimap','collectMultimap(x -> Math.floorMod(x, 2))',[['{0=[2], 1=[1, 3]}'],['{}'],['{0=[0, 2, 2], 1=[-1]}']],'Сгруппируйте все элементы по чётности в multimap.'),
 ('collectSortedList','collectSortedList(Comparator.reverseOrder())',[['[3, 2, 1]'],['[]'],['[2, 2, 0, -1]']],'Соберите один список в порядке убывания.'),
 ('concatMap','concatMap(x -> Flux.just(x, x * 10))',[['1','10','2','20','3','30'],[],['-1','-10','0','0','2','20','2','20']],'Последовательно разверните x в [x, x*10], сохранив порядок.'),
 ('concatMapDelayError','concatMapDelayError(x -> Flux.just(x, x * 10))',[['1','10','2','20','3','30'],[],['-1','-10','0','0','2','20','2','20']],'Разверните x в [x, x*10] последовательно с отложенной обработкой ошибки.'),
 ('concatMapIterable','concatMapIterable(x -> List.of(x, x * 10))',[['1','10','2','20','3','30'],[],['-1','-10','0','0','2','20','2','20']],'Последовательно разверните Iterable [x, x*10].'),
 ('flatMapIterable','flatMapIterable(x -> List.of(x, x * 10))',[['1','10','2','20','3','30'],[],['-1','-10','0','0','2','20','2','20']],'Разверните каждый элемент в Iterable [x, x*10].'),
 ('flatMapSequential','flatMapSequential(x -> Mono.just(x * 10))',[['10','20','30'],[],['-10','0','20','20']],'Подписывайтесь на внутренние Mono конкурентно, выдавайте результаты в порядке входа.'),
 ('flatMapSequentialDelayError','flatMapSequentialDelayError(x -> Mono.just(x * 10), 2, 1)',[['10','20','30'],[],['-10','0','20','20']],'Сохраните порядок при concurrency=2, prefetch=1 и отложенной ошибке.'),
 ('flatMapDelayError','flatMapDelayError(x -> Mono.just(x * 10), 2, 1)',[['10','20','30'],[],['-10','0','20','20']],'Объедините результаты внутренних Mono с отложенной ошибкой, concurrency=2 и prefetch=1.'),
 ('concatWithValues','concatWithValues(7, 8)',[['1','2','3','7','8'],['7','8'],['-1','0','2','2','7','8']],'Добавьте 7 и 8 после завершения источника.'),
 ('count','count()',[['3'],['0'],['4']],'Посчитайте элементы.'),
 ('delayElements','delayElements(Duration.ofMillis(100))',F,'Задерживайте каждый элемент на 100 мс.'),
 ('delaySequence','delaySequence(Duration.ofSeconds(1))',F,'Сдвиньте всю последовательность во времени на секунду.'),
 ('distinct','distinct()',[['1','2','3'],[],['-1','0','2']],'Удалите повторы по всей последовательности.'),
 ('distinctUntilChanged','distinctUntilChanged()',[['1','2','3'],[],['-1','0','2']],'Удалите только соседние повторы.'),
 ('elementAt','elementAt(1, 99)',[['2'],['99'],['0']],'Получите элемент с индексом 1 или 99, если его нет.'),
 ('groupBy','groupBy(x -> Math.floorMod(x, 2)).flatMap(g -> g.collectList().map(v -> g.key() + ":" + v)).sort()',[['0:[2]','1:[1, 3]'],[],['0:[0, 2, 2]','1:[-1]']],'Сгруппируйте элементы по чётности, соберите группы и отсортируйте строковые результаты.'),
 ('hasElement','hasElement(2)',[['true'],['false'],['true']],'Проверьте наличие значения 2.'),
 ('hasElements','hasElements()',[['true'],['false'],['true']],'Проверьте наличие хотя бы одного элемента.'),
 ('ignoreElements','ignoreElements()',[[]]*3,'Игнорируйте элементы, сохраните сигнал завершения.'),
 ('index','index().map(t -> t.getT1() + ":" + t.getT2())',[['0:1','1:2','2:3'],[],['0:-1','1:0','2:2','3:2']],'Пронумеруйте элементы с нуля и выдайте строки индекс:значение.'),
 ('last','last(99)',[['3'],['99'],['2']],'Получите последний элемент или 99 для пустого источника.'),
 ('limitRate','limitRate(2)',F,'Ограничьте размер запросов upstream до двух элементов.'),
 ('limitRequest','limitRequest(2)',[['1','2'],[],['-1','0']],'Ограничьте общее число запрашиваемых элементов двумя; изучите устаревший limitRequest.'),
 ('next','next()',[['1'],[],['-1']],'Преобразуйте Flux в Mono первого элемента.'),
 ('onBackpressureBuffer','onBackpressureBuffer(8)',F,'Буферизуйте до восьми элементов при медленном потребителе.'),
 ('onBackpressureDrop','onBackpressureDrop()',F,'При отсутствии demand отбрасывайте элементы.'),
 ('onBackpressureError','onBackpressureError()',F,'При отсутствии demand завершайте поток ошибкой переполнения.'),
 ('onBackpressureLatest','onBackpressureLatest()',F,'При отсутствии demand сохраняйте только последнее значение.'),
 ('parallel','parallel(2).runOn(Schedulers.parallel()).map(x -> x * 10).sequential().sort()',[['10','20','30'],[],['-10','0','20','20']],'Обработайте значения на двух rails, объедините и отсортируйте.'),
 ('publishNext','publishNext()',[['1'],[],['-1']],'Разделите первый элемент через устаревший publishNext; изучите shareNext.'),
 ('shareNext','shareNext()',[['1'],[],['-1']],'Разделите Mono первого элемента между подписчиками.'),
 ('reduce','reduce(Integer::sum)',[['6'],[],['3']],'Сложите элементы без начального значения; пустота остаётся пустотой.'),
 ('reduceWith','reduceWith(() -> 10, Integer::sum)',[['16'],['10'],['13']],'Сложите элементы с начальным значением 10, создаваемым на подписку.'),
 ('replay','replay().autoConnect(1)',F,'Создайте ConnectableFlux с воспроизведением истории и автоподключением.'),
 ('sample','sample(Duration.ofSeconds(1))',[['3'],[],['2']],'Сэмплируйте последнее значение каждую секунду; финальное значение выдаётся при завершении.'),
 ('sampleFirst','sampleFirst(Duration.ofSeconds(1))',[['1'],[],['-1']],'Выдайте первый элемент в секундном окне; остальные синхронные элементы подавите.'),
 ('sampleTimeout','sampleTimeout(x -> Mono.delay(Duration.ofSeconds(1)))',[['3'],[],['2']],'Выдавайте элемент после периода тишины; финальное значение выдайте при завершении.'),
 ('scan','scan(Integer::sum)',[['1','3','6'],[],['-1','-1','1','3']],'Выдавайте промежуточные суммы без seed.'),
 ('scanWith','scanWith(() -> 10, Integer::sum)',[['10','11','13','16'],['10'],['10','9','9','11','13']],'Выдайте seed=10 и промежуточные суммы.'),
 ('single','single()',[{'error':'java.lang.IndexOutOfBoundsException'},{'error':'java.util.NoSuchElementException'},{'error':'java.lang.IndexOutOfBoundsException'}],'Потребуйте ровно один элемент; проверяйте ошибки cardinality.'),
 ('singleOrEmpty','singleOrEmpty()',[{'error':'java.lang.IndexOutOfBoundsException'},[],{'error':'java.lang.IndexOutOfBoundsException'}],'Разрешите пустоту, но запретите более одного элемента.'),
 ('skip','skip(2)',[['3'],[],['2','2']],'Пропустите первые два элемента.'),
 ('skipLast','skipLast(2)',[['1'],[],['-1','0']],'Пропустите последние два элемента.'),
 ('skipUntil','skipUntil(x -> x >= 2)',[['2','3'],[],['2','2']],'Пропускайте до первого значения >=2, включите его в результат.'),
 ('skipUntilOther','skipUntilOther(Mono.just(1))',F,'Откройте пропуск элементов сигналом другого Publisher.'),
 ('skipWhile','skipWhile(x -> x < 2)',[['2','3'],[],['2','2']],'Пропускайте начальные значения <2.'),
 ('sort','sort(Comparator.reverseOrder())',[['3','2','1'],[],['2','2','0','-1']],'Выдайте элементы в порядке убывания.'),
 ('startWith','startWith(7, 8)',[['7','8','1','2','3'],['7','8'],['7','8','-1','0','2','2']],'Добавьте 7 и 8 перед источником.'),
 ('switchMap','switchMap(x -> Mono.just(x * 10))',[['10','20','30'],[],['-10','0','20','20']],'Переключайтесь на новый Mono(x*10), отменяя предыдущий внутренний источник.'),
 ('switchOnFirst','switchOnFirst((signal, p) -> signal.hasValue() && signal.get() < 0 ? p.map(x -> -x) : p)',[['1','2','3'],[],['1','0','-2','-2']],'Если первый элемент отрицательный, измените знак всех элементов; иначе сохраните их.'),
 ('take','take(2)',[['1','2'],[],['-1','0']],'Возьмите первые два элемента и отмените upstream.'),
 ('takeLast','takeLast(2)',[['2','3'],[],['2','2']],'Оставьте последние два элемента.'),
 ('takeUntil','takeUntil(x -> x == 2)',[['1','2'],[],['-1','0','2']],'Принимайте элементы до первого 2 включительно.'),
 ('takeWhile','takeWhile(x -> x < 2)',[['1'],[],['-1','0']],'Принимайте начальные элементы <2, исключив первый не подходящий.'),
 ('toIterable','toIterable()',None,''),
 ('zipWithIterable','zipWithIterable(List.of(10, 20), Integer::sum)',[['11','22'],[],['9','20']],'Сложите попарно источник с Iterable [10,20].'),
 ('withLatestFrom','withLatestFrom(Mono.just(10), Integer::sum)',[['11','12','13'],[],['9','10','12','12']],'К каждому элементу прибавьте последнее значение второго источника (10).'),
]:
    if n=='toIterable': continue
    err='java.lang.IllegalStateException'
    if n=='scanWith': err={'values':['10'],'error':'java.lang.IllegalStateException'}
    if n=='startWith': err={'values':['7','8'],'error':'java.lang.IllegalStateException'}
    flux(n,'return source.'+chain+';',exp,task,err)
flux('toIterable','return Flux.defer(() -> Flux.fromIterable(source.toIterable()));',F,'Преобразуйте Flux в блокирующий Iterable и обратно. Только учебная синхронная граница.')
flux('toStream','return Flux.using(source::toStream, Flux::fromStream, java.util.stream.Stream::close);',F,'Преобразуйте Flux в Stream и обратно; закройте Stream через using.')
flux('getPrefetch','return Mono.just(source.getPrefetch() >= -1);',[['true']]*3,'Прочитайте подсказку prefetch; -1 обозначает неопределённое значение.',err=['true'])
for n in ['create','push']:
    flux(n,f'return Flux.{n}(sink -> {{ if (input.failure()) sink.error(new IllegalStateException("boom")); else {{ input.values().forEach(sink::next); sink.complete(); }} }});',F,'Адаптируйте callback источник: выдайте входные значения или ошибку. Для push предполагается один поток-производитель.')
for n,body in [('fromArray','Flux.fromArray(input.checkedValues().toArray(Integer[]::new))'),('fromIterable','Flux.fromIterable(input.checkedValues())'),('fromStream','Flux.fromStream(() -> input.checkedValues().stream())')]:
    flux(n,'return '+body+';',F,'Создайте Flux из входной коллекции через '+n+'.')
flux('range','return Flux.range(0, input.checkedValues().size());',[['0','1','2'],[],['0','1','2','3']],'Создайте диапазон от 0 длиной, равной размеру входа.')
flux('interval','return Flux.interval(Duration.ofSeconds(1)).take(input.checkedValues().size());',[['0','1','2'],[],['0','1','2','3']],'Выдавайте счётчик раз в секунду, ограничьте количество размером входа.')
flux('generate','return Flux.generate(() -> input.checkedValues().iterator(), (it, sink) -> { if (it.hasNext()) sink.next(it.next()); else sink.complete(); return it; });',F,'Выдавайте один элемент итератора за вызов генератора; завершите после последнего.')
for n in ['concat','concatDelayError','merge','mergeDelayError','mergeSequential','mergeSequentialDelayError']:
    args='source, Flux.just(9)'
    if n in ['mergeDelayError','mergeSequentialDelayError']:args='1, '+args
    body=f'return Flux.{n}({args});'
    exp=[['1','2','3','9'],['9'],['-1','0','2','2','9']]
    err={'values':['9'],'error':'java.lang.IllegalStateException'} if 'DelayError' in n else 'java.lang.IllegalStateException'
    flux(n,body,exp,'Объедините source и Flux.just(9) через '+n+'. Исследуйте порядок подписок и момент ошибки.',err)
for n in ['mergeComparing','mergeComparingDelayError','mergeOrdered','mergePriority','mergePriorityDelayError']:
    args='source, Flux.just(1, 4)'
    if n=='mergeComparingDelayError': args='1, Comparator.<Integer>naturalOrder(), '+args
    if n=='mergePriorityDelayError': args='1, Comparator.<Integer>naturalOrder(), '+args
    flux(n,f'return Flux.{n}({args});',[['1','1','2','3','4'],['1','4'],['-1','0','1','2','2','4']] if 'Priority' not in n else [['1','2','3','1','4'],['1','4'],['-1','0','2','2','1','4']],'Объедините отсортированный source и [1,4] через '+n+'. Priority выбирает минимум только среди доступных сейчас элементов.',{'values':['1','4'],'error':'java.lang.IllegalStateException'} if 'DelayError' in n or n=='mergeOrdered' else 'java.lang.IllegalStateException')
for n in ['mergeComparingWith','mergeOrderedWith']:
    flux(n,f'return source.{n}(Flux.just(1, 4), Comparator.naturalOrder());',[['1','1','2','3','4'],['1','4'],['-1','0','1','2','2','4']],'Объедините два отсортированных источника: source и [1,4].', {'values':['1','4'],'error':'java.lang.IllegalStateException'} if n=='mergeOrderedWith' else 'java.lang.IllegalStateException')
flux('combineLatest','return Flux.combineLatest(source, Mono.just(10), Integer::sum);',[['13'],[],['12']],'Комбинируйте последние значения source и Mono.just(10). Синхронный source подписывается первым и успевает завершиться.')
flux('zip','return Flux.zip(source, Flux.just(10, 20), Integer::sum);',[['11','22'],[],['9','20']],'Соедините попарно source и [10,20] и сложите значения.')
flux('switchOnNext','return Flux.switchOnNext(source.map(x -> Mono.just(x * 10)));',[['10','20','30'],[],['-10','0','20','20']],'Преобразуйте source в Publisher<Publisher<Integer>> и переключайтесь на последний.')
flux('join','return source.join(Flux.just(10, 20), x -> Mono.never(), y -> Mono.never(), Integer::sum);',[['11','12','13','21','22','23'],[],['9','10','12','12','19','20','22','22']],'Соедините перекрывающиеся по времени элементы с [10,20]; интервалы остаются открытыми.')
flux('groupJoin','return source.groupJoin(Flux.just(10, 20), x -> Mono.never(), y -> Mono.never(), (x, right) -> right.map(y -> x + y)).flatMap(p -> p);',[['11','12','13','21','22','23'],[],['9','10','12','12','19','20','22','22']],'Создайте для каждого левого элемента группу совпадающих правых элементов и разверните суммы.')
IMPORTS='''import dev.adel.trainer.core.*;
import org.reactivestreams.Publisher;
import reactor.core.publisher.*;
import reactor.core.scheduler.Schedulers;
import reactor.core.observability.DefaultSignalListener;
import reactor.util.context.Context;
import reactor.util.function.Tuple2;
import reactor.util.retry.Retry;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
'''
def write(path,text):
    p=ROOT/path;p.parent.mkdir(parents=True,exist_ok=True);p.write_text(text)
def main():
    specs=sorted(SPECS,key=lambda s:(s['type'],s['name']))
    catalog=[]
    for s in specs:
        t,n=s['type'],s['name'];cls=n[0].upper()+n[1:]+'Exercise';folder=t.lower()
        examples=[]
        for i,label in enumerate(['Обычный вход','Пустой вход','Граничные значения','Ошибка источника']):
            exp=s['expected'][i] if i<3 else s['error']
            if exp is None: exp=[]
            if isinstance(exp,str):exp={'error':exp}
            if isinstance(exp,list):exp={'values':exp}
            examples.append(dict(scenario=i,title=label,values=exp.get('values',[]),error=exp.get('error'),cancel=s['cancel']))
        item={k:s[k] for k in ['type','name','task']};item['id']=t+'.'+n;item['className']=cls;item['examples']=examples
        item['javadoc']=f'https://projectreactor.io/docs/core/3.8.7/api/reactor/core/publisher/{t}.html'
        catalog.append(item)
        pre=f'package dev.adel.trainer.{{section}}.{folder};\n\n'+IMPORTS+f'\n/** {s["task"]} */\n@SuppressWarnings({{"deprecation", "removal"}})\npublic class {cls} implements Exercise {{\n    @Override\n    public Publisher<?> apply(Input input) {{\n        {t}<Integer> source = input.{folder}();\n'
        student=pre.replace('{section}','exercises')+f'        // Условие и четыре кейса: docs/{folder}/{n}.md\n        throw new UnsupportedOperationException("TODO: {t}.{n}");\n    }}\n}}\n'
        path=Path(f'src/main/java/dev/adel/trainer/exercises/{folder}/{cls}.java')
        if not (ROOT/path).exists():write(path,student)
        solution=pre.replace('{section}','solutions')+'\n'.join('        '+line for line in s['body'].splitlines())+'\n    }\n}\n'
        write(Path(f'src/test/java/dev/adel/trainer/solutions/{folder}/{cls}.java'),solution)
        inputs=[[2],[],[-1]] if t=='Mono' else [[1,2,3],[],[-1,0,2,2]]
        doc=f'# {t}.{n}\n\n{s["task"]}\n\nРеализуйте `apply(Input input)` в `src/main/java/dev/adel/trainer/exercises/{folder}/{cls}.java`.\nИспользуйте изучаемый метод; тесты проверяют поведение, а не наличие его имени в коде.\n\n| Кейс | Вход | Ожидаемые onNext | Завершение |\n|---|---|---|---|\n'
        for e in examples:
            v=inputs[e['scenario']] if e['scenario']<3 else 'onError(IllegalStateException("boom"))'
            terminal='cancel после проверки отсутствия сигналов' if e['cancel'] else e['error'] or 'onComplete'
            doc+=f"| {e['title']} | `{v}` | `{e['values']}` | `{terminal}` |\n"
        doc+=f'\nПроверка: `./gradlew exerciseTest -Poperator={t}.{n}`\n\n[Документация API]({item["javadoc"]}) · [Эталон](../../src/test/java/dev/adel/trainer/solutions/{folder}/{cls}.java)\n\nТаймеры в тестах работают с виртуальным временем. `input.events()` — счётчик наблюдаемых побочных эффектов; `input.failure()` указывает ошибочный вход. В фабричных операторах вход может намеренно не использоваться — следуйте условию.\n'
        write(Path(f'docs/{folder}/{n}.md'),doc)
    write(Path('src/main/resources/catalog.json'),json.dumps(catalog,ensure_ascii=False,indent=2)+'\n')
    write(Path('docs/CATALOG.md'),'# Каталог Reactor 3.8.7\n\n308 имён публичных методов: 118 Mono + 190 Flux. Каждый имеет четыре проверяемых сценария. Перегрузки не считаются отдельными операторами. Включены deprecated и служебные методы.\n\n'+ '\n'.join(f'- [{s["id"]}]({s["type"].lower()}/{s["name"]}.md) — {s["task"]}' for s in catalog)+'\n')
    print(f'Generated {len(catalog)} lessons, {len(catalog)*4} cases. Student files preserved.')
if __name__=='__main__':main()
