package com.example.content

object VerifiedAthkarRepository {

    private val ayatAlKursi =
        "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ\n" +
            "﴿اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ ۗ مَن ذَا الَّذِي يَشْفَعُ عِندَهُ إِلَّا بِإِذْنِهِ ۚ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ ۖ وَلَا يُحِيطُونَ بِشَيْءٍ مِّنْ عِلْمِهِ إِلَّا بِمَا شَاءَ ۚ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ ۖ وَلَا يَئُودُهُ حِفْظُهُمَا ۚ وَهُوَ الْعَلِيُّ الْعَظِيمُ﴾"

    private val muawwidhat =
        "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ\n" +
            "﴿قُلْ هُوَ اللَّهُ أَحَدٌ ۝ اللَّهُ الصَّمَدُ ۝ لَمْ يَلِدْ وَلَمْ يُولَدْ ۝ وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ﴾\n\n" +
            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ\n" +
            "﴿قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ ۝ مِن شَرِّ مَا خَلَقَ ۝ وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ ۝ وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ ۝ وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ﴾\n\n" +
            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ\n" +
            "﴿قُلْ أَعُوذُ بِرَبِّ النَّاسِ ۝ مَلِكِ النَّاسِ ۝ إِلَٰهِ النَّاسِ ۝ مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ ۝ الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ ۝ مِنَ الْجِنَّةِ وَالنَّاسِ﴾"

    private val sayyidAlIstighfar =
        "«اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ»."

    val allAthkar: List<ThikrItem> = listOf(
        // ==================== أذكار الصباح ====================
        ThikrItem(
            id = "morning_kursi",
            categoryId = AthkarCategoryId.MORNING,
            title = "آية الكرسي",
            arabicText = ayatAlKursi,
            targetCount = 1,
            reference = "سورة البقرة: ٢٥٥ | صحيح الترغيب (حصن المسلم)",
            virtue = "من قالها حين يصبح أُجير من الجن حتى يمسي."
        ),
        ThikrItem(
            id = "morning_muawwidhat",
            categoryId = AthkarCategoryId.MORNING,
            title = "المعوذات (الإخلاص والفلق والناس)",
            arabicText = muawwidhat,
            targetCount = 3,
            reference = "رواه أبو داود والترمذي (حسن صحيح)",
            virtue = "من قالها حين يصبح وحين يمسي ثلاث مرات كفته من كل شيء."
        ),
        ThikrItem(
            id = "morning_asbahna_mulk",
            categoryId = AthkarCategoryId.MORNING,
            title = "ذكر إصباح الملك لله",
            arabicText = "«أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، رَبِّ أَسْأَلُكَ خَيْرَ مَا فِي هَذَا الْيَوْمِ وَخَيْرَ مَا بَعْدَهُ، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا فِي هَذَا الْيَوْمِ وَشَرِّ مَا بَعْدَهُ، رَبِّ أَعُوذُ بِكَ مِنَ الْكَسَلِ وَسُوءِ الْكِبَرِ، رَبِّ أَعُوذُ بِكَ مِنْ عَذَابٍ فِي النَّارِ وَعَذَابٍ فِي الْقَبْرِ».",
            targetCount = 1,
            reference = "رواه مسلم (٢٧٢٣)",
            virtue = "توحيدٌ وثناءٌ وسؤالٌ لخير اليوم والاستعاذة من شره."
        ),
        ThikrItem(
            id = "morning_sayyid_istighfar",
            categoryId = AthkarCategoryId.MORNING,
            title = "سيد الاستغفار",
            arabicText = sayyidAlIstighfar,
            targetCount = 1,
            reference = "رواه البخاري (٦٣٠٦)",
            virtue = "من قالها من النهار موقناً بها فمات من يومه قبل أن يمسي فهو من أهل الجنة."
        ),
        ThikrItem(
            id = "morning_bika_asbahna",
            categoryId = AthkarCategoryId.MORNING,
            title = "اللهم بك أصبحنا",
            arabicText = "«اللَّهُمَّ بِكَ أَصْبَحْنَا، وَبِكَ أَمْسَيْنَا، وَبِكَ نَحْيَا، وَبِكَ نَمُوتُ، وَإِلَيْكَ النُّشُورُ».",
            targetCount = 1,
            reference = "رواه الترمذي (٣٣٩١) وصححه الألباني",
            virtue = "تجديد التوكل والافتقار إلى الله مع بداية اليوم."
        ),
        ThikrItem(
            id = "morning_bismillah_la_yadurr",
            categoryId = AthkarCategoryId.MORNING,
            title = "بسم الله الذي لا يضر مع اسمه شيء",
            arabicText = "«بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ».",
            targetCount = 3,
            reference = "رواه أبو داود (٥٠٨٨) والترمذي (٣٣٨٨)",
            virtue = "من قالها ثلاثاً إذا أصبح لم تصبه فجأة بلاء حتى يمسي."
        ),
        ThikrItem(
            id = "morning_raditu",
            categoryId = AthkarCategoryId.MORNING,
            title = "الرضا بالله رباً",
            arabicText = "«رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ نَبِيًّا».",
            targetCount = 3,
            reference = "رواه أحمد وأبو داود (حصن المسلم)",
            virtue = "من قالها حين يصبح وحين يمسي ثلاثاً كان حقاً على الله أن يرضيه يوم القيامة."
        ),
        ThikrItem(
            id = "morning_afini",
            categoryId = AthkarCategoryId.MORNING,
            title = "دعاء العافية",
            arabicText = "«اللَّهُمَّ عَافِنِي فِي بَدَنِي، اللَّهُمَّ عَافِنِي فِي سَمْعِي، اللَّهُمَّ عَافِنِي فِي بَصَرِي، لَا إِلَهَ إِلَّا أَنْتَ».",
            targetCount = 3,
            reference = "رواه أبو داود (٥٠٩٠) وأحمد",
            virtue = "سؤال الله العافية في البدن والسمع والبصر."
        ),
        ThikrItem(
            id = "morning_hasbi_allah",
            categoryId = AthkarCategoryId.MORNING,
            title = "حسبي الله لا إله إلا هو",
            arabicText = "«حَسْبِيَ اللَّهُ لَا إِلَهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ».",
            targetCount = 7,
            reference = "أخرجه أبو داود (٥٠٨١) موقوفاً (حصن المسلم)",
            virtue = "تفويض الأمر والاعتماد التام على الله عز وجل."
        ),
        ThikrItem(
            id = "morning_tahlil_10",
            categoryId = AthkarCategoryId.MORNING,
            title = "التهليل في الصباح",
            arabicText = "«لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ».",
            targetCount = 10,
            reference = "رواه النسائي وصححه الألباني",
            virtue = "حرزٌ من الشيطان ورفعةٌ في الدرجات ومغفرةٌ للخطايا."
        ),
        ThikrItem(
            id = "morning_subhanallah_100",
            categoryId = AthkarCategoryId.MORNING,
            title = "سبحان الله وبحمده",
            arabicText = "«سُبْحَانَ اللَّهِ وَبِحَمْدِهِ».",
            targetCount = 100,
            reference = "رواه مسلم (٢٦٩٢)",
            virtue = "لم يأت أحد يوم القيامة بأفضل مما جاء به إلا أحد قال مثل ما قال أو زاد عليه."
        ),

        // ==================== أذكار المساء ====================
        ThikrItem(
            id = "evening_kursi",
            categoryId = AthkarCategoryId.EVENING,
            title = "آية الكرسي",
            arabicText = ayatAlKursi,
            targetCount = 1,
            reference = "سورة البقرة: ٢٥٥ | حصن المسلم",
            virtue = "من قالها حين يمسي أُجير من الجن حتى يصبح."
        ),
        ThikrItem(
            id = "evening_muawwidhat",
            categoryId = AthkarCategoryId.EVENING,
            title = "المعوذات (الإخلاص والفلق والناس)",
            arabicText = muawwidhat,
            targetCount = 3,
            reference = "رواه أبو داود والترمذي (حسن صحيح)",
            virtue = "من قالها حين يمسي ثلاث مرات كفته من كل شيء."
        ),
        ThikrItem(
            id = "evening_amsayna_mulk",
            categoryId = AthkarCategoryId.EVENING,
            title = "ذكر إمساء الملك لله",
            arabicText = "«أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، رَبِّ أَسْأَلُكَ خَيْرَ مَا فِي هَذِهِ اللَّيْلَةِ وَخَيْرَ مَا بَعْدَهَا، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا فِي هَذِهِ اللَّيْلَةِ وَشَرِّ مَا بَعْدَهَا، رَبِّ أَعُوذُ بِكَ مِنَ الْكَسَلِ وَسُوءِ الْكِبَرِ، رَبِّ أَعُوذُ بِكَ مِنْ عَذَابٍ فِي النَّارِ وَعَذَابٍ فِي الْقَبْرِ».",
            targetCount = 1,
            reference = "رواه مسلم (٢٧٢٣)",
            virtue = "الالتجاء إلى الله وسؤال خير الليلة والوقاية من شرها."
        ),
        ThikrItem(
            id = "evening_sayyid_istighfar",
            categoryId = AthkarCategoryId.EVENING,
            title = "سيد الاستغفار",
            arabicText = sayyidAlIstighfar,
            targetCount = 1,
            reference = "رواه البخاري (٦٣٠٦)",
            virtue = "من قالها من الليل وهو موقن بها فمات قبل أن يصبح فهو من أهل الجنة."
        ),
        ThikrItem(
            id = "evening_bika_amsayna",
            categoryId = AthkarCategoryId.EVENING,
            title = "اللهم بك أمسينا",
            arabicText = "«اللَّهُمَّ بِكَ أَمْسَيْنَا، وَبِكَ أَصْبَحْنَا، وَبِكَ نَحْيَا، وَبِكَ نَمُوتُ، وَإِلَيْكَ الْمَصِيرُ».",
            targetCount = 1,
            reference = "رواه الترمذي (٣٣٩١)",
            virtue = "إقرارٌ بأن المحيا والممات والمصير بيد الله وحده."
        ),
        ThikrItem(
            id = "evening_kalimat_tammaat",
            categoryId = AthkarCategoryId.EVENING,
            title = "أعوذ بكلمات الله التامات",
            arabicText = "«أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ».",
            targetCount = 3,
            reference = "رواه مسلم (٢٧٠٩)",
            virtue = "حفظٌ من كل ذي شر في المساء والليل."
        ),
        ThikrItem(
            id = "evening_bismillah_la_yadurr",
            categoryId = AthkarCategoryId.EVENING,
            title = "بسم الله الذي لا يضر مع اسمه شيء",
            arabicText = "«بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ».",
            targetCount = 3,
            reference = "رواه أبو داود والترمذي",
            virtue = "لم تضره فجأة بلاء حتى يصبح بإذن الله."
        ),
        ThikrItem(
            id = "evening_ya_hayyu",
            categoryId = AthkarCategoryId.EVENING,
            title = "يا حي يا قيوم برحمتك أستغيث",
            arabicText = "«يَا حَيُّ يَا قَيُّومُ بِرَحْمَتِكَ أَسْتَغِيثُ، أَصْلِحْ لِي شَأْنِي كُلَّهُ، وَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ».",
            targetCount = 1,
            reference = "رواه الحاكم وصححه الألباني في صحيح الترغيب",
            virtue = "دعاء جامع لإصلاح الشأن كله والاستعانة بالله."
        ),
        ThikrItem(
            id = "evening_subhanallah_100",
            categoryId = AthkarCategoryId.EVENING,
            title = "سبحان الله وبحمده",
            arabicText = "«سُبْحَانَ اللَّهِ وَبِحَمْدِهِ».",
            targetCount = 100,
            reference = "رواه مسلم (٢٦٩٢)",
            virtue = "أجرٌ عظيم ومضاعفةٌ للحسنات عند المداومة عليها مساءً."
        ),

        // ==================== أذكار بعد الصلاة ====================
        ThikrItem(
            id = "prayer_istighfar_salam",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "الاستغفار والسلام",
            arabicText = "«أَسْتَغْفِرُ اللَّهَ» (ثلاثاً)\n«اللَّهُمَّ أَنْتَ السَّلَامُ، وَمِنْكَ السَّلَامُ، تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ».",
            targetCount = 1,
            reference = "رواه مسلم (٥٩١)",
            virtue = "أول ما يُستفتح به الذكر عقب التسليم من الصلاة المكتوبة."
        ),
        ThikrItem(
            id = "prayer_tahlil_mani",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "التهليل عقب الصلاة",
            arabicText = "«لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، اللَّهُمَّ لَا مَانِعَ لِمَا أَعْطَيْتَ، وَلَا مُعْطِيَ لِمَا مَنَعْتَ، وَلَا يَنْفَعُ ذَا الْجَدِّ مِنْكَ الْجَدُّ».",
            targetCount = 1,
            reference = "متفق عليه: البخاري (٨٤٤) ومسلم (٥٩٣)",
            virtue = "إقرارٌ بتفرد الله بالعطاء والمنع والغنى."
        ),
        ThikrItem(
            id = "prayer_tasbeeh_33",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "التسبيح دبر الصلاة",
            arabicText = "«سُبْحَانَ اللَّهِ».",
            targetCount = 33,
            reference = "رواه مسلم (٥٩٧)",
            virtue = "الجزء الأول من الباقيات الصالحات دبر كل صلاة."
        ),
        ThikrItem(
            id = "prayer_tahmid_33",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "التحميد دبر الصلاة",
            arabicText = "«الْحَمْدُ لِلَّهِ».",
            targetCount = 33,
            reference = "رواه مسلم (٥٩٧)",
            virtue = "الحمد لله ثلاثاً وثلاثين دبر كل صلاة مكتوبة."
        ),
        ThikrItem(
            id = "prayer_takbir_33",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "التكبير دبر الصلاة",
            arabicText = "«اللَّهُ أَكْبَرُ».",
            targetCount = 33,
            reference = "رواه مسلم (٥٩٧)",
            virtue = "تمام التسع والتسعين من التسبيح والتحميد والتكبير."
        ),
        ThikrItem(
            id = "prayer_tamam_100",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "تمام المائة",
            arabicText = "«لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ».",
            targetCount = 1,
            reference = "رواه مسلم (٥٩٧)",
            virtue = "غُفرت خطاياه وإن كانت مثل زبد البحر."
        ),
        ThikrItem(
            id = "prayer_kursi",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "آية الكرسي بعد الصلاة",
            arabicText = ayatAlKursi,
            targetCount = 1,
            reference = "رواه النسائي في السنن الكبرى وصححه الألباني",
            virtue = "من قرأها دبر كل صلاة مكتوبة لم يمنعه من دخول الجنة إلا أن يموت."
        ),
        ThikrItem(
            id = "prayer_ainni",
            categoryId = AthkarCategoryId.AFTER_PRAYER,
            title = "دعاء الإعانة على الذكر",
            arabicText = "«اللَّهُمَّ أَعِنِّي عَلَى ذِكْرِكَ، وَشُكْرِكَ، وَحُسْنِ عِبَادَتِكَ».",
            targetCount = 1,
            reference = "رواه أبو داود (١٥٢٢) والنسائي",
            virtue = "وصية النبي ﷺ لمعاذ بن جبل رضي الله عنه ألا يدعها دبر كل صلاة."
        ),

        // ==================== أذكار النوم ====================
        ThikrItem(
            id = "sleep_kursi",
            categoryId = AthkarCategoryId.SLEEP,
            title = "آية الكرسي قبل النوم",
            arabicText = ayatAlKursi,
            targetCount = 1,
            reference = "رواه البخاري (٢٣١١)",
            virtue = "لن يزال عليك من الله حافظ ولا يقربنك شيطان حتى تصبح."
        ),
        ThikrItem(
            id = "sleep_khawatim_baqarah",
            categoryId = AthkarCategoryId.SLEEP,
            title = "آخر آيتين من سورة البقرة",
            arabicText = "﴿آمَنَ الرَّسُولُ بِمَا أُنزِلَ إِلَيْهِ مِن رَّبِّهِ وَالْمُؤْمِنُونَ ۚ كُلٌّ آمَنَ بِاللَّهِ وَمَلَائِكَتِهِ وَكُتُبِهِ وَرُسُلِهِ لَا نُفَرِّقُ بَيْنَ أَحَدٍ مِّن رُّسُلِهِ ۚ وَقَالُوا سَمِعْنَا وَأَطَعْنَا ۖ غُفْرَانَكَ رَبَّنَا وَإِلَيْكَ الْمَصِيرُ ۝ لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا ۚ لَهَا مَا كَسَبَتْ وَعَلَيْهَا مَا اكْتَسَبَتْ ۗ رَبَّنَا لَا تُؤَاخِذْنَا إِن نَّسِينَا أَوْ أَخْطَأْنَا ۚ رَبَّنَا وَلَا تَحْمِلْ عَلَيْنَا إِصْرًا كَمَا حَمَلْتَهُ عَلَى الَّذِينَ مِن قَبْلِنَا ۚ رَبَّنَا وَلَا تُحَمِّلْنَا مَا لَا طَاقَةَ لَنَا بِهِ ۖ وَاعْفُ عَنَّا وَاغْفِرْ لَنَا وَارْحَمْنَا ۚ أَنتَ مَوْلَانَا فَانصُرْنَا عَلَى الْقَوْمِ الْكَافِرِينَ﴾",
            targetCount = 1,
            reference = "متفق عليه: البخاري (٥٠٠٩) ومسلم (٨٠٧)",
            virtue = "من قرأ بالآيتين من آخر سورة البقرة في ليلة كفتاه."
        ),
        ThikrItem(
            id = "sleep_muawwidhat",
            categoryId = AthkarCategoryId.SLEEP,
            title = "النفث بالمعوذات",
            arabicText = "يجمع كفيه ثم ينفث فيهما فيقرأ فيهما:\n$muawwidhat\nثم يمسح بهما ما استطاع من جسده، يبدأ بهما على رأسه ووجهه وما أقبل من جسده.",
            targetCount = 3,
            reference = "رواه البخاري (٥٠١٧)",
            virtue = "هدي النبي ﷺ عند إرادة النوم كل ليلة."
        ),
        ThikrItem(
            id = "sleep_bismika_rabbi",
            categoryId = AthkarCategoryId.SLEEP,
            title = "باسمك ربي وضعت جنبي",
            arabicText = "«بِاسْمِكَ رَبِّي وَضَعْتُ جَنْبِي، وَبِكَ أَرْفَعُهُ، فَإِنْ أَمْسَكْتَ نَفْسِي فَارْحَمْهَا، وَإِنْ أَرْسَلْتَهَا فَاحْفَظْهَا بِمَا تَحْفَظُ بِهِ عِبَادَكَ الصَّالِحِينَ».",
            targetCount = 1,
            reference = "متفق عليه: البخاري (٦٣٢٠) ومسلم (٢٧١٤)",
            virtue = "استيداع النفس لله تعالى عند النوم."
        ),
        ThikrItem(
            id = "sleep_qini_adhabak",
            categoryId = AthkarCategoryId.SLEEP,
            title = "اللهم قني عذابك",
            arabicText = "«اللَّهُمَّ قِنِي عَذَابَكَ يَوْمَ تَبْعَثُ عِبَادَكَ».",
            targetCount = 3,
            reference = "رواه أبو داود (٥٠٤٥) والترمذي (٣٣٩٨)",
            virtue = "كان ﷺ يضع يده اليمنى تحت خده ويقولها ثلاث مرات."
        ),
        ThikrItem(
            id = "sleep_tasbeeh_fatimah",
            categoryId = AthkarCategoryId.SLEEP,
            title = "التسبيح والتحميد والتكبير قبل النوم",
            arabicText = "«سُبْحَانَ اللَّهِ» (٣٣ مرة)\n«الْحَمْدُ لِلَّهِ» (٣٣ مرة)\n«اللَّهُ أَكْبَرُ» (٣٤ مرة).",
            targetCount = 1,
            reference = "متفق عليه: البخاري (٣١١٣) ومسلم (٢٧٢٧)",
            virtue = "خير من خادم كما أوصى بذلك النبي ﷺ علياً وفاطمة رضي الله عنهما."
        ),
        ThikrItem(
            id = "sleep_aslamtu_nafsi",
            categoryId = AthkarCategoryId.SLEEP,
            title = "دعاء تفويض الأمر عند النوم",
            arabicText = "«اللَّهُمَّ أَسْلَمْتُ نَفْسِي إِلَيْكَ، وَفَوَّضْتُ أَمْرِي إِلَيْكَ، وَوَجَّهْتُ وَجْهِي إِلَيْكَ، وَأَلْجَأْتُ ظَهْرِي إِلَيْكَ، رَغْبَةً وَرَهْبَةً إِلَيْكَ، لَا مَلْجَأَ وَلَا مَنْجَا مِنْكَ إِلَّا إِلَيْكَ، آمَنْتُ بِكِتَابِكَ الَّذِي أَنْزَلْتَ، وَبِنَبِيِّكَ الَّذِي أَرْسَلْتَ».",
            targetCount = 1,
            reference = "متفق عليه: البخاري (٢٤٧) ومسلم (٢٧١٠)",
            virtue = "من مات من ليلته مات على الفطرة."
        ),
        ThikrItem(
            id = "sleep_bismika_amutu",
            categoryId = AthkarCategoryId.SLEEP,
            title = "باسمك اللهم أموت وأحيا",
            arabicText = "«بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا».",
            targetCount = 1,
            reference = "رواه البخاري (٦٣١٢)",
            virtue = "ذكرٌ موجز مبارك عند إغماض العينين للنوم."
        )
    )

    val tasbeehPresets: List<TasbeehPreset> = listOf(
        TasbeehPreset(
            id = "subhanallah",
            phrase = "سُبْحَانَ اللَّهِ",
            subtitle = "تنزيه الله تعالى عن كل نقص",
            defaultTarget = 33,
            reference = "رواه مسلم"
        ),
        TasbeehPreset(
            id = "alhamdulillah",
            phrase = "الْحَمْدُ لِلَّهِ",
            subtitle = "تملأ الميزان",
            defaultTarget = 33,
            reference = "رواه مسلم"
        ),
        TasbeehPreset(
            id = "allahuakbar",
            phrase = "اللَّهُ أَكْبَرُ",
            subtitle = "إجلال الله وتعظيمه",
            defaultTarget = 34,
            reference = "رواه مسلم"
        ),
        TasbeehPreset(
            id = "subhanallah_wabihamdihi",
            phrase = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
            subtitle = "كلمتان خفيفتان على اللسان ثقيلتان في الميزان",
            defaultTarget = 100,
            reference = "متفق عليه"
        ),
        TasbeehPreset(
            id = "astaghfirullah",
            phrase = "أَسْتَغْفِرُ اللَّهَ",
            subtitle = "الاستغفار والتوبة إلى الله",
            defaultTarget = 100,
            reference = "رواه مسلم"
        ),
        TasbeehPreset(
            id = "tahlil",
            phrase = "لَا إِلَهَ إِلَّا اللَّهُ",
            subtitle = "أفضل الذكر لا إله إلا الله",
            defaultTarget = 100,
            reference = "رواه الترمذي"
        ),
        TasbeehPreset(
            id = "salawat",
            phrase = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ",
            subtitle = "من صلى عليّ صلاة صلى الله عليه بها عشراً",
            defaultTarget = 100,
            reference = "رواه مسلم"
        )
    )

    fun byCategory(categoryId: AthkarCategoryId): List<ThikrItem> {
        return allAthkar.filter { it.categoryId == categoryId }
    }

    fun findById(id: String): ThikrItem? {
        return allAthkar.firstOrNull { it.id == id }
    }
}
