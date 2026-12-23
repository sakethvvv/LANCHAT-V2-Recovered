package com.saketh.lanchat.settings;

import android.content.Context;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKt;
import com.saketh.lanchat.domain.model.ThemeMode;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: UserPreferencesRepository.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\n¨\u0006&"}, d2 = {"Lcom/saketh/lanchat/settings/UserPreferencesRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "themeModeFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/saketh/lanchat/domain/model/ThemeMode;", "getThemeModeFlow", "()Lkotlinx/coroutines/flow/Flow;", "deviceIdFlow", "", "getDeviceIdFlow", "displayNameFlow", "getDisplayNameFlow", "listeningPortFlow", "", "getListeningPortFlow", "isOnboardingCompletedFlow", "", "setThemeMode", "", "mode", "(Lcom/saketh/lanchat/domain/model/ThemeMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDisplayName", HintConstants.AUTOFILL_HINT_NAME, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setListeningPort", "port", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setOnboardingCompleted", "completed", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrCreateDeviceId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultDisplayName", "PreferencesKeys", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserPreferencesRepository {
    public static final int $stable = 8;
    private final Context context;
    private final Flow<String> deviceIdFlow;
    private final Flow<String> displayNameFlow;
    private final Flow<Boolean> isOnboardingCompletedFlow;
    private final Flow<Integer> listeningPortFlow;
    private final Flow<ThemeMode> themeModeFlow;

    /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$getOrCreateDeviceId$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository", f = "UserPreferencesRepository.kt", i = {0, 1}, l = {80, 84}, m = "getOrCreateDeviceId", n = {"this", "newId"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserPreferencesRepository.this.getOrCreateDeviceId(this);
        }
    }

    public UserPreferencesRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        final Flow $this$map$iv = UserPreferencesRepositoryKt.getDataStore(this.context).getData();
        this.themeModeFlow = new Flow<ThemeMode>() { // from class: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$1

            /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$1$2", f = "UserPreferencesRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Preferences preferences = (Preferences) value;
                            String str = (String) preferences.get(UserPreferencesRepository.PreferencesKeys.INSTANCE.getTHEME_MODE());
                            ThemeMode themeMode = Intrinsics.areEqual(str, "LIGHT") ? ThemeMode.LIGHT : Intrinsics.areEqual(str, "DARK") ? ThemeMode.DARK : ThemeMode.DARK;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(themeMode, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ThemeMode> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        final Flow $this$map$iv2 = UserPreferencesRepositoryKt.getDataStore(this.context).getData();
        this.deviceIdFlow = new Flow<String>() { // from class: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$2

            /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$2$2", f = "UserPreferencesRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Preferences preferences = (Preferences) value;
                            String str = (String) preferences.get(UserPreferencesRepository.PreferencesKeys.INSTANCE.getDEVICE_ID());
                            if (str == null) {
                                str = "";
                            }
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super String> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv2.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        final Flow $this$map$iv3 = UserPreferencesRepositoryKt.getDataStore(this.context).getData();
        this.displayNameFlow = new Flow<String>() { // from class: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$3

            /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ UserPreferencesRepository this$0;

                /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$3$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$3$2", f = "UserPreferencesRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, UserPreferencesRepository userPreferencesRepository) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = userPreferencesRepository;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Preferences preferences = (Preferences) value;
                            String strDefaultDisplayName = (String) preferences.get(UserPreferencesRepository.PreferencesKeys.INSTANCE.getDISPLAY_NAME());
                            if (strDefaultDisplayName == null) {
                                strDefaultDisplayName = this.this$0.defaultDisplayName();
                            }
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(strDefaultDisplayName, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super String> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv3.collect(new AnonymousClass2(flowCollector, this), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        final Flow $this$map$iv4 = UserPreferencesRepositoryKt.getDataStore(this.context).getData();
        this.listeningPortFlow = new Flow<Integer>() { // from class: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$4

            /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$4$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$4$2", f = "UserPreferencesRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Preferences preferences = (Preferences) value;
                            Integer num = (Integer) preferences.get(UserPreferencesRepository.PreferencesKeys.INSTANCE.getLISTENING_PORT());
                            Integer numBoxInt = Boxing.boxInt(num != null ? num.intValue() : 8888);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(numBoxInt, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv4.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        final Flow $this$map$iv5 = UserPreferencesRepositoryKt.getDataStore(this.context).getData();
        this.isOnboardingCompletedFlow = new Flow<Boolean>() { // from class: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$5

            /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$5$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$special$$inlined$map$5$2", f = "UserPreferencesRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Preferences preferences = (Preferences) value;
                            Boolean bool = (Boolean) preferences.get(UserPreferencesRepository.PreferencesKeys.INSTANCE.getONBOARDING_COMPLETED());
                            Boolean boolBoxBoolean = Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv5.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/saketh/lanchat/settings/UserPreferencesRepository$PreferencesKeys;", "", "<init>", "()V", "THEME_MODE", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getTHEME_MODE", "()Landroidx/datastore/preferences/core/Preferences$Key;", "DEVICE_ID", "getDEVICE_ID", "DISPLAY_NAME", "getDISPLAY_NAME", "LISTENING_PORT", "", "getLISTENING_PORT", "ONBOARDING_COMPLETED", "", "getONBOARDING_COMPLETED", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class PreferencesKeys {
        public static final PreferencesKeys INSTANCE = new PreferencesKeys();
        private static final Preferences.Key<String> THEME_MODE = androidx.datastore.preferences.core.PreferencesKeys.stringKey("theme_mode");
        private static final Preferences.Key<String> DEVICE_ID = androidx.datastore.preferences.core.PreferencesKeys.stringKey("device_id");
        private static final Preferences.Key<String> DISPLAY_NAME = androidx.datastore.preferences.core.PreferencesKeys.stringKey("display_name");
        private static final Preferences.Key<Integer> LISTENING_PORT = androidx.datastore.preferences.core.PreferencesKeys.intKey("listening_port");
        private static final Preferences.Key<Boolean> ONBOARDING_COMPLETED = androidx.datastore.preferences.core.PreferencesKeys.booleanKey("onboarding_completed");

        private PreferencesKeys() {
        }

        public final Preferences.Key<String> getTHEME_MODE() {
            return THEME_MODE;
        }

        public final Preferences.Key<String> getDEVICE_ID() {
            return DEVICE_ID;
        }

        public final Preferences.Key<String> getDISPLAY_NAME() {
            return DISPLAY_NAME;
        }

        public final Preferences.Key<Integer> getLISTENING_PORT() {
            return LISTENING_PORT;
        }

        public final Preferences.Key<Boolean> getONBOARDING_COMPLETED() {
            return ONBOARDING_COMPLETED;
        }
    }

    public final Flow<ThemeMode> getThemeModeFlow() {
        return this.themeModeFlow;
    }

    public final Flow<String> getDeviceIdFlow() {
        return this.deviceIdFlow;
    }

    public final Flow<String> getDisplayNameFlow() {
        return this.displayNameFlow;
    }

    public final Flow<Integer> getListeningPortFlow() {
        return this.listeningPortFlow;
    }

    public final Flow<Boolean> isOnboardingCompletedFlow() {
        return this.isOnboardingCompletedFlow;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$setThemeMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$setThemeMode$2", f = "UserPreferencesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07502 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ ThemeMode $mode;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07502(ThemeMode themeMode, Continuation<? super C07502> continuation) {
            super(2, continuation);
            this.$mode = themeMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07502 c07502 = new C07502(this.$mode, continuation);
            c07502.L$0 = obj;
            return c07502;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C07502) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutablePreferences preferences = (MutablePreferences) this.L$0;
                    preferences.set(PreferencesKeys.INSTANCE.getTHEME_MODE(), this.$mode.name());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setThemeMode(ThemeMode mode, Continuation<? super Unit> continuation) {
        Object objEdit = PreferencesKt.edit(UserPreferencesRepositoryKt.getDataStore(this.context), new C07502(mode, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$setDisplayName$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$setDisplayName$2", f = "UserPreferencesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07472 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cleanName;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07472(String str, Continuation<? super C07472> continuation) {
            super(2, continuation);
            this.$cleanName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07472 c07472 = new C07472(this.$cleanName, continuation);
            c07472.L$0 = obj;
            return c07472;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C07472) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutablePreferences preferences = (MutablePreferences) this.L$0;
                    preferences.set(PreferencesKeys.INSTANCE.getDISPLAY_NAME(), this.$cleanName);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setDisplayName(String name, Continuation<? super Unit> continuation) {
        String string = StringsKt.trim((CharSequence) name).toString();
        if (string.length() == 0) {
            string = defaultDisplayName();
        }
        String cleanName = string;
        Object objEdit = PreferencesKt.edit(UserPreferencesRepositoryKt.getDataStore(this.context), new C07472(cleanName, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$setListeningPort$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$setListeningPort$2", f = "UserPreferencesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07482 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $port;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07482(int i, Continuation<? super C07482> continuation) {
            super(2, continuation);
            this.$port = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07482 c07482 = new C07482(this.$port, continuation);
            c07482.L$0 = obj;
            return c07482;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C07482) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutablePreferences preferences = (MutablePreferences) this.L$0;
                    preferences.set(PreferencesKeys.INSTANCE.getLISTENING_PORT(), Boxing.boxInt(this.$port));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setListeningPort(int port, Continuation<? super Unit> continuation) {
        Object objEdit = PreferencesKt.edit(UserPreferencesRepositoryKt.getDataStore(this.context), new C07482(port, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$setOnboardingCompleted$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$setOnboardingCompleted$2", f = "UserPreferencesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07492 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $completed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07492(boolean z, Continuation<? super C07492> continuation) {
            super(2, continuation);
            this.$completed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07492 c07492 = new C07492(this.$completed, continuation);
            c07492.L$0 = obj;
            return c07492;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C07492) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutablePreferences preferences = (MutablePreferences) this.L$0;
                    preferences.set(PreferencesKeys.INSTANCE.getONBOARDING_COMPLETED(), Boxing.boxBoolean(this.$completed));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object setOnboardingCompleted(boolean completed, Continuation<? super Unit> continuation) {
        Object objEdit = PreferencesKt.edit(UserPreferencesRepositoryKt.getDataStore(this.context), new C07492(completed, null), continuation);
        return objEdit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getOrCreateDeviceId(Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        UserPreferencesRepository userPreferencesRepository;
        Object objFirst;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                userPreferencesRepository = this;
                Flow<String> flow = userPreferencesRepository.deviceIdFlow;
                anonymousClass1.L$0 = userPreferencesRepository;
                anonymousClass1.label = 1;
                objFirst = FlowKt.first(flow, anonymousClass1);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                userPreferencesRepository = (UserPreferencesRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            case 2:
                String newId = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                return newId;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String current = (String) objFirst;
        if (true ^ StringsKt.isBlank(current)) {
            return current;
        }
        String newId2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(newId2, "toString(...)");
        DataStore dataStore = UserPreferencesRepositoryKt.getDataStore(userPreferencesRepository.context);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(newId2, null);
        anonymousClass1.L$0 = newId2;
        anonymousClass1.label = 2;
        if (PreferencesKt.edit(dataStore, anonymousClass2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return newId2;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.settings.UserPreferencesRepository$getOrCreateDeviceId$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserPreferencesRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.settings.UserPreferencesRepository$getOrCreateDeviceId$2", f = "UserPreferencesRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $newId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$newId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$newId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MutablePreferences preferences = (MutablePreferences) this.L$0;
                    preferences.set(PreferencesKeys.INSTANCE.getDEVICE_ID(), this.$newId);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String defaultDisplayName() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String model = StringsKt.take(StringsKt.replace$default(MODEL, " ", "-", false, 4, (Object) null), 12);
        int rand = RangesKt.random(new IntRange(1000, 9999), Random.INSTANCE);
        return model + "-" + rand;
    }
}
