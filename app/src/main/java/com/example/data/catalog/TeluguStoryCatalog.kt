package com.example.data.catalog

import com.example.R
import com.example.data.model.AppNotificationItem
import com.example.data.model.CoinPack
import com.example.data.model.StoryCategory
import com.example.data.model.SubscriptionPlan
import com.example.data.model.TeluguEpisode
import com.example.data.model.TeluguStory

object TeluguStoryCatalog {

    val stories: List<TeluguStory> = listOf(
        // 1. THRILLER - Featured #1
        TeluguStory(
            id = "charminar_chaya",
            teluguTitle = "చార్మినార్ ఛాయ",
            englishSubtitle = "Shadow of Charminar",
            narratorTelugu = "వాయిస్: అర్జున్ వర్మ",
            category = StoryCategory.THRILLER,
            rating = 4.9f,
            playsDisplay = "4.8M",
            badgeText = "TOP #1",
            isFeatured = true,
            isTrendingRank = 1,
            teluguSynopsis = "అర్ధరాత్రి వర్షంలో పాతబస్తీ వీధుల్లో అదృశ్యమవుతున్న రహస్య కేసులను ఛేదించడానికి డిటెక్టివ్ విక్రమ్ వేసే ప్రతి అడుగులో ఉత్కంఠ దాగి ఉంది.",
            coverResId = R.drawable.img_cover_thriller_1796718789337,
            accentHex = 0xFFFF2E54,
            episodes = listOf(
                TeluguEpisode(
                    id = "charminar_ep1",
                    storyId = "charminar_chaya",
                    episodeNumber = 1,
                    teluguTitle = "వర్షపు రాత్రిలో మొదటి ఫోన్ కాల్",
                    durationSeconds = 95,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "హైదరాబాద్ పాతబస్తీలో అర్ధరాత్రి ఒంటి గంటకు కుండపోత వర్షం కురుస్తోంది.",
                        "చార్మినార్ గడియారం గంట కొట్టిన మరుక్షణమే ఇన్‌స్పెక్టర్ విక్రమ్ ఫోన్ మోగింది.",
                        "అవతలి వైపు నుండి వణుకుతున్న గొంతుతో ఒక అజ్ఞాత వ్యక్తి మాట్లాడాడు.",
                        "సార్, గోల్కొండ కోట వెనుక ఉన్న పాత భవనంలో ఒక రహస్య డైరీ దొరికింది. దానిలో రేపటి నేరం గురించి రాసి ఉంది.",
                        "విక్రమ్ తన రెయిన్‌కోట్ వేసుకుని, జీపు స్టార్ట్ చేసి చీకటి వీధుల్లోకి దూసుకెళ్లాడు."
                    )
                ),
                TeluguEpisode(
                    id = "charminar_ep2",
                    storyId = "charminar_chaya",
                    episodeNumber = 2,
                    teluguTitle = "అదృశ్యమైన గడియారం రహస్యం",
                    durationSeconds = 110,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "పాత భవనం లోపల దీపం వెలుగులో ఒక ఆగిపోయిన బంగారు గడియారం పడి ఉంది.",
                        "ఆ గడియారం సరిగ్గా రాత్రి రెండు గంటల పదిహేను నిమిషాల వద్ద ఆగిపోయింది.",
                        "గడియారం వెనుక భాగంలో తెలుగులో చిన్నగా ఒక సంకేతం చెక్కి ఉంది.",
                        "ఆ సంకేతాన్ని చదివిన విక్రమ్ ఒక్కసారిగా ఆశ్చర్యపోయాడు. అది పదేళ్ల క్రితం మూసివేసిన కేసు నంబర్.",
                        "అకస్మాత్తుగా పై అంతస్తు నుండి అడుగుల శబ్దం వినిపించింది."
                    )
                ),
                TeluguEpisode(
                    id = "charminar_ep3",
                    storyId = "charminar_chaya",
                    episodeNumber = 3,
                    teluguTitle = "నిజాం కాలపు సొరంగం",
                    durationSeconds = 125,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "విక్రమ్ టార్చ్ లైట్ వేసుకుని మెట్లు ఎక్కేసరికి అక్కడ ఎవరూ లేరు, కానీ గోడపై ఒక రహస్య ద్వారం తెరిచి ఉంది.",
                        "ఆ ద్వారం నేరుగా నిజాం కాలం నాటి భూగర్భ సొరంగంలోకి దారి తీసింది.",
                        "సొరంగం గోడలపై తాజాగా వేసిన చిత్రాలు ఒక పెద్ద కుట్రను బయటపెట్టాయి.",
                        "విక్రమ్ ఆధారాలను ఫోటో తీస్తుండగానే, వెనుక ఉన్న భారీ రాతి తలుపు ఒక్కసారిగా మూసుకుపోయింది.",
                        "ఇప్పుడు ఈ చీకటి సొరంగం నుండి బయటపడే దారి అతని తెలివితేటలపైనే ఆధారపడి ఉంది."
                    )
                ),
                TeluguEpisode(
                    id = "charminar_ep4",
                    storyId = "charminar_chaya",
                    episodeNumber = 4,
                    teluguTitle = "ముసుగు వెనుక ఉన్న నిజం",
                    durationSeconds = 130,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "గాలి వచ్చే చిన్న రంధ్రాన్ని గమనించిన విక్రమ్, పాత ఇనుప రాడ్ సహాయంతో బయటికి దారి చేసుకున్నాడు.",
                        "బయటికి రాగానే ఎదురుగా నిలబడిన వ్యక్తిని చూసి విక్రమ్ కళ్లు పెద్దవయ్యాయి.",
                        "అతను మరెవరో కాదు, నగరంలోని అత్యంత గౌరవనీయమైన వ్యాపారవేత్త రుద్ర ప్రతాప్.",
                        "రుద్ర ప్రతాప్ నవ్వుతూ, విక్రమ్ నీవు చాలా తొందరగా నిజాన్ని చేరుకున్నావు అన్నాడు.",
                        "ఆ రాత్రి వర్షంలో ఇద్దరి మధ్య జరిగిన మాటల యుద్ధం కథను ఊహించని మలుపు తిప్పింది."
                    )
                ),
                TeluguEpisode(
                    id = "charminar_ep5",
                    storyId = "charminar_chaya",
                    episodeNumber = 5,
                    teluguTitle = "చివరి తీర్పు",
                    durationSeconds = 140,
                    isFreeByDefault = false,
                    coinCost = 20,
                    teluguSegments = listOf(
                        "విక్రమ్ అప్పటికే తన జేబులోని మైక్రోఫోన్ ద్వారా రుద్ర ప్రతాప్ ఒప్పుకోలు మొత్తాన్ని పోలీస్ కంట్రోల్ రూమ్‌కు పంపాడు.",
                        "నిమిషాల వ్యవధిలో సైరన్ల శబ్దంతో పాతబస్తీ మొత్తం మారుమోగింది.",
                        "పదేళ్ల నాటి రహస్యానికి చివరకు న్యాయం జరిగింది.",
                        "వర్షం వెలిసి ఆకాశంలో సూర్యోదయం కనిపిస్తుండగా, విక్రమ్ చార్మినార్ వైపు చూసి ప్రశాంతంగా ఊపిరి పీల్చుకున్నాడు.",
                        "కానీ అతని ఫోన్‌లో మరో కొత్త సందేశం మెరిసింది. రెండవ సీజన్ త్వరలో ప్రారంభం కానుంది."
                    )
                )
            )
        ),

        // 2. ROMANCE - Featured #2
        TeluguStory(
            id = "araku_prema_gali",
            teluguTitle = "అరకు ప్రేమ గాలి",
            englishSubtitle = "Breeze of Araku",
            narratorTelugu = "వాయిస్: కావ్య శ్రీ",
            category = StoryCategory.ROMANCE,
            rating = 4.9f,
            playsDisplay = "3.9M",
            badgeText = "BLOCKBUSTER",
            isFeatured = true,
            isTrendingRank = 2,
            teluguSynopsis = "మంచు కురిసే అరకు లోయలో అనుకోకుండా కలిసిన కార్తీక్ మరియు మధురల హృదయాన్ని హత్తుకునే మధురమైన ప్రేమ ప్రయాణం.",
            coverResId = R.drawable.img_cover_romance_1796718789040,
            accentHex = 0xFFFF8A00,
            episodes = listOf(
                TeluguEpisode(
                    id = "araku_ep1",
                    storyId = "araku_prema_gali",
                    episodeNumber = 1,
                    teluguTitle = "మంచు రైలులో తొలి పరిచయం",
                    durationSeconds = 90,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "విశాఖపట్నం నుండి అరకు వెళ్లే విస్టాడోమ్ రైలు నెమ్మదిగా కొండల మధ్య సాగుతోంది.",
                        "కిటికీ పక్కన కూర్చున్న మధుర తన స్కెచ్ బుక్‌లో మంచు కొండలను గీస్తోంది.",
                        "రైలు సొరంగంలోకి ప్రవేశించినప్పుడు గాలికి ఆమె గీసిన చిత్రం ఎగిరి ఎదురు సీట్లో ఉన్న కార్తీక్ చేతిలో పడింది.",
                        "కార్తీక్ ఆ చిత్రాన్ని చూసి, ప్రకృతిని ఇంత అందంగా బంధించిన చేతులు ఎవరివో అని చిరునవ్వుతో తిరిగి ఇచ్చాడు.",
                        "ఆ చిన్న చిరునవ్వే వారిద్దరి జీవితాల్లో కొత్త వసంతానికి నాంది పలికింది."
                    )
                ),
                TeluguEpisode(
                    id = "araku_ep2",
                    storyId = "araku_prema_gali",
                    episodeNumber = 2,
                    teluguTitle = "కాఫీ తోటలలో సాయంత్రం",
                    durationSeconds = 105,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "అరకు కాఫీ తోటల సువాసన మధ్య సూర్యాస్తమయం బంగారు రంగులో మెరుస్తోంది.",
                        "కార్తీక్ ఒక ఫోటోగ్రాఫర్, తన తాతయ్య జ్ఞాపకాలను వెతుక్కుంటూ అరకు వచ్చాడు.",
                        "మధుర అక్కడి గిరిజన పాఠశాలలో పిల్లలకు చిత్రలేఖనం నేర్పిస్తోంది.",
                        "వేడి వేడి అరకు కాఫీ తాగుతూ ఇద్దరూ తమ చిన్ననాటి కలలను పంచుకున్నారు.",
                        "సమయం ఎలా గడిచిందో కూడా తెలియకుండా ఆకాశంలో నక్షత్రాలు వెలిగాయి."
                    )
                ),
                TeluguEpisode(
                    id = "araku_ep3",
                    storyId = "araku_prema_gali",
                    episodeNumber = 3,
                    teluguTitle = "చెప్పలేని మనసు మాట",
                    durationSeconds = 115,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "మరుసటి రోజు ఉదయం మంచు తెరల మధ్య చెక్క వంతెనపై ఇద్దరూ నడుస్తున్నారు.",
                        "మధుర హైదరాబాద్ తిరిగి వెళ్లే సమయం దగ్గర పడిందని చెప్పగానే కార్తీక్ మౌనంగా ఉండిపోయాడు.",
                        "తన మనసులోని ప్రేమను చెప్పాలనుకున్న ప్రతిసారి ఏదో సంకోచం అతన్ని ఆపుతోంది.",
                        "అదే సమయంలో మధుర తన డైరీలో కార్తీక్ గురించి రాసిన కవితను అతనికి బహుమతిగా ఇచ్చింది.",
                        "ఆ కవిత చదువుతుండగా కార్తీక్ కళ్లలో ఆనందభాష్పాలు మెరిశాయి."
                    )
                ),
                TeluguEpisode(
                    id = "araku_ep4",
                    storyId = "araku_prema_gali",
                    episodeNumber = 4,
                    teluguTitle = "దూరాల మధ్య బంధం",
                    durationSeconds = 120,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "నగరానికి తిరిగి వచ్చిన తర్వాత కూడా అరకు జ్ఞాపకాలు మధురను వీడలేదు.",
                        "ప్రతి రోజూ రాత్రి తొమ్మిది గంటలకు కార్తీక్ పంపే వాయిస్ నోట్లు ఆమెకు కొత్త ఉత్సాహాన్ని ఇచ్చాయి.",
                        "కానీ మధుర ఇంట్లో ఆమెకు విదేశీ సంబంధం ఖాయం చేయడానికి ఏర్పాట్లు మొదలయ్యాయి.",
                        "తన ప్రేమ కోసం నిలబడాలా లేక తల్లిదండ్రుల మాట వినాలా అనే సందిగ్ధంలో మధుర చిక్కుకుంది."
                    )
                ),
                TeluguEpisode(
                    id = "araku_ep5",
                    storyId = "araku_prema_gali",
                    episodeNumber = 5,
                    teluguTitle = "వంతెనపై మళ్లీ కలుద్దాం",
                    durationSeconds = 135,
                    isFreeByDefault = false,
                    coinCost = 20,
                    teluguSegments = listOf(
                        "మధుర ధైర్యం చేసి తన తండ్రితో కార్తీక్ గురించి మనసు విప్పి మాట్లాడింది.",
                        "కార్తీక్ స్వయంగా మధుర ఇంటికి వచ్చి తన నిజాయితీతో, గౌరవంతో అందరి మనసు గెలుచుకున్నాడు.",
                        "నెల రోజుల తర్వాత, అదే అరకు చెక్క వంతెనపై దీపాల వెలుగులో వారిద్దరూ మళ్లీ కలుసుకున్నారు.",
                        "ప్రేమ అనేది మాటల్లో కాదు, మనసుల నమ్మకంలో ఉంటుందని వారి కథ నిరూపించింది."
                    )
                )
            )
        ),

        // 3. MYTHOLOGY & HISTORY - Featured #3
        TeluguStory(
            id = "vijayanagara_simham",
            teluguTitle = "విజయనగర సింహం",
            englishSubtitle = "Lion of Vijayanagara",
            narratorTelugu = "వాయిస్: శ్రీనివాస రావు",
            category = StoryCategory.MYTHOLOGY,
            rating = 5.0f,
            playsDisplay = "5.4M",
            badgeText = "EPIC SAGA",
            isFeatured = true,
            isTrendingRank = 3,
            teluguSynopsis = "శ్రీకృష్ణదేవరాయల స్వర్ణయుగంలో తెలుగు సాహిత్యం, ధైర్యసాహసాలు మరియు సామ్రాజ్య రక్షణ కోసం పోరాడిన ఒక వీర సేనాని గాథ.",
            coverResId = R.drawable.img_cover_mythology_1796718789599,
            accentHex = 0xFFFFB800,
            episodes = listOf(
                TeluguEpisode(
                    id = "vijaya_ep1",
                    storyId = "vijayanagara_simham",
                    episodeNumber = 1,
                    teluguTitle = "హంపీ వీధులలో రత్నాల రాశులు",
                    durationSeconds = 100,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "తుంగభద్ర నది తీరాన వెలసిన విజయనగర సామ్రాజ్యం బంగారు వెలుగులతో ప్రకాశిస్తోంది.",
                        "బజారు వీధులలో వజ్రాలు, వైఢూర్యాలు రాశులుగా పోసి అమ్ముతున్న అద్భుత దృశ్యం.",
                        "భువనవిజయం సభలో అష్టదిగ్గజ కవులు తెలుగు కవితా మాధుర్యాన్ని పంచుతున్నారు.",
                        "అలాంటి సమయంలో సరిహద్దు నుండి ఒక వేగు గుర్రంపై వేగంగా దూసుకొచ్చి రహస్య సందేశం అందించాడు."
                    )
                ),
                TeluguEpisode(
                    id = "vijaya_ep2",
                    storyId = "vijayanagara_simham",
                    episodeNumber = 2,
                    teluguTitle = "సేనాని రుద్రమనాయుడి ప్రతిజ్ఞ",
                    durationSeconds = 115,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "రాయలవారి ఆజ్ఞ మేరకు యువ సేనాని రుద్రమనాయుడు తన కత్తిని ఆకాశం వైపు ఎత్తి ప్రతిజ్ఞ చేశాడు.",
                        "మాతృభూమి రక్షణ కోసం నా చివరి రక్తపు బొట్టు వరకు పోరాడతానని సభలో గర్జించాడు.",
                        "ఆ రాత్రి ఆలయ ప్రాంగణంలో దీపాల వెలుగులో రణభేరి మోగింది.",
                        "వేలాది మంది తెలుగు సైనికులు జై విజయనగరం అనే నినాదంతో కదలివెళ్లారు."
                    )
                ),
                TeluguEpisode(
                    id = "vijaya_ep3",
                    storyId = "vijayanagara_simham",
                    episodeNumber = 3,
                    teluguTitle = "కొండవీడు దుర్గం ముట్టడి",
                    durationSeconds = 125,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "ఎత్తైన కొండవీడు కోట గోడలు శత్రు సైన్యానికి అభేద్యంగా కనిపించాయి.",
                        "కానీ రుద్రమనాయుడు అద్భుతమైన యుద్ధ వ్యూహంతో రాత్రిపూట రహస్య మార్గాన్ని కనుగొన్నాడు.",
                        "తుఫాను గాలుల మధ్య కాగడాల వెలుగులో జరిగిన పోరాటం చరిత్రలో నిలిచిపోయింది."
                    )
                ),
                TeluguEpisode(
                    id = "vijaya_ep4",
                    storyId = "vijayanagara_simham",
                    episodeNumber = 4,
                    teluguTitle = "రాజగురువు ఉపదేశం",
                    durationSeconds = 110,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "యుద్ధం మాత్రమే కాదు, ధర్మం మరియు కరుణే నిజమైన రాజ్యానికి పునాది అని రాజగురువు ఉపదేశించారు.",
                        "ప్రజల సంక్షేమమే రాజు యొక్క ప్రథమ కర్తవ్యమని రాయలు చాటిచెప్పారు."
                    )
                ),
                TeluguEpisode(
                    id = "vijaya_ep5",
                    storyId = "vijayanagara_simham",
                    episodeNumber = 5,
                    teluguTitle = "స్వర్ణ రథోత్సవం",
                    durationSeconds = 130,
                    isFreeByDefault = false,
                    coinCost = 20,
                    teluguSegments = listOf(
                        "విజయంతో తిరిగి వచ్చిన సేనానిని హంపీ ప్రజలు పూలవర్షంతో ఆహ్వానించారు.",
                        "విరూపాక్ష ఆలయ ప్రాంగణంలో బంగారు రథం కదులుతుండగా దేశభాషలందు తెలుగు లెస్స అనే నినాదం మారుమోగింది."
                    )
                )
            )
        ),

        // 4. HORROR & MYSTERY
        TeluguStory(
            id = "rakta_punnami_bangala",
            teluguTitle = "రక్త పున్నమి బంగళా",
            englishSubtitle = "Bungalow of the Blood Moon",
            narratorTelugu = "వాయిస్: సందీప్ కిరణ్",
            category = StoryCategory.HORROR,
            rating = 4.8f,
            playsDisplay = "3.2M",
            badgeText = "18+ హారర్",
            isFeatured = true,
            isTrendingRank = 4,
            teluguSynopsis = "మర్రిచెట్ల అడవి మధ్యలో యాభై ఏళ్లుగా మూసి ఉన్న పురాతన బంగళాలో ప్రతి పున్నమి రాత్రి వెలిగే దీపం వెనుక ఉన్న భయానక రహస్యం.",
            coverResId = R.drawable.img_cover_horror_1796718788362,
            accentHex = 0xFFDC2626,
            episodes = listOf(
                TeluguEpisode(
                    id = "horror_ep1",
                    storyId = "rakta_punnami_bangala",
                    episodeNumber = 1,
                    teluguTitle = "అడవిలో దారి తప్పిన కారు",
                    durationSeconds = 95,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "ఆ రాత్రి ఆకాశంలో చంద్రుడు ఎర్రగా రక్తపు రంగులో మెరుస్తున్నాడు.",
                        "నల్లమల అడవి మార్గంలో వెళ్తున్న నలుగురు స్నేహితుల కారు అకస్మాత్తుగా ఆగిపోయింది.",
                        "ఫోన్ సిగ్నల్స్ పూర్తిగా పోయాయి. చుట్టూ దట్టమైన పొగమంచు ఆవరించింది.",
                        "దూరంగా మర్రిచెట్ల మధ్య ఒక పురాతన బంగళా మెట్లు మీద నూనె దీపం వెలుగుతూ కనిపించింది."
                    )
                ),
                TeluguEpisode(
                    id = "horror_ep2",
                    storyId = "rakta_punnami_bangala",
                    episodeNumber = 2,
                    teluguTitle = "మూడో గదిలోని గజ్జెల శబ్దం",
                    durationSeconds = 105,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "బంగళా తలుపు నెట్టగానే కీచుమనే శబ్దంతో అది దానంతట అదే తెరుచుకుంది.",
                        "లోపల దుమ్ము పట్టిన పాత ఫోటో ఫ్రేమ్‌లో ఒక యువతి కళ్లు తమనే చూస్తున్నట్లు అనిపించింది.",
                        "సరిగ్గా పన్నెండు గంటలకు పై అంతస్తులోని మూడో గది నుండి గజ్జెల శబ్దం వినిపించడం మొదలైంది."
                    )
                ),
                TeluguEpisode(
                    id = "horror_ep3",
                    storyId = "rakta_punnami_bangala",
                    episodeNumber = 3,
                    teluguTitle = "వంద ఏళ్ల శాపం",
                    durationSeconds = 120,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "పాత గ్రంథాలయంలో దొరికిన తాళపత్రాల ద్వారా ఆ బంగళాలో జరిగిన అన్యాయం గురించి తెలిసింది.",
                        "ఒక అమాయక నాట్యకళాకారిణి ఆత్మ ఇంకా న్యాయం కోసం ఎదురుచూస్తోంది."
                    )
                ),
                TeluguEpisode(
                    id = "horror_ep4",
                    storyId = "rakta_punnami_bangala",
                    episodeNumber = 4,
                    teluguTitle = "చీకటి నుండి బయటపడే పోరాటం",
                    durationSeconds = 115,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "దీపం ఆరిపోకముందే బంగళాలోని రహస్య పెట్టెను తెరిచి ఆ ఆత్మకు శాంతి చేకూర్చాలని రవి నిర్ణయించుకున్నాడు.",
                        "ప్రతి అడుగులో భయం వెంటాడుతున్నా ధైర్యంతో ముందుకు సాగారు."
                    )
                ),
                TeluguEpisode(
                    id = "horror_ep5",
                    storyId = "rakta_punnami_bangala",
                    episodeNumber = 5,
                    teluguTitle = "ఉదయపు వెలుగు",
                    durationSeconds = 125,
                    isFreeByDefault = false,
                    coinCost = 20,
                    teluguSegments = listOf(
                        "సత్యం బయటపడటంతో బంగళాలోని భయానక గాలులు ఒక్కసారిగా ప్రశాంతమయ్యాయి.",
                        "తెల్లవారుజామున పక్షుల కిలకిలారావాల మధ్య స్నేహితులు సురక్షితంగా అడవి దాటి బయటపడ్డారు."
                    )
                )
            )
        ),

        // 5. FAMILY & DRAMA
        TeluguStory(
            id = "godavari_gunde_chappudu",
            teluguTitle = "గోదావరి గుండె చప్పుడు",
            englishSubtitle = "Heartbeat of Godavari",
            narratorTelugu = "వాయిస్: పద్మజా దేవి",
            category = StoryCategory.DRAMA,
            rating = 4.9f,
            playsDisplay = "2.7M",
            badgeText = "FAMILY HIT",
            isFeatured = false,
            isTrendingRank = 5,
            teluguSynopsis = "కోనసీమ పచ్చని పొలాల మధ్య ఉమ్మడి కుటుంబంలోని అనుబంధాలు, త్యాగాలు మరియు తరం మారినా చెదరని ప్రేమల హృద్యమైన కథ.",
            coverResId = R.drawable.img_cover_romance_1796718789040,
            accentHex = 0xFF10B981,
            episodes = listOf(
                TeluguEpisode(
                    id = "godavari_ep1",
                    storyId = "godavari_gunde_chappudu",
                    episodeNumber = 1,
                    teluguTitle = "సంక్రాంతి పండుగ సందడి",
                    durationSeconds = 95,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "కోనసీమలోని పెద్దింటి వాకిలి రంగురంగుల ముగ్గులతో, గొబ్బెమ్మలతో కళకళలాడుతోంది.",
                        "పట్టణం నుండి కొడుకులు, కోడళ్లు రావడంతో రాఘవయ్య గారి ఇల్లు ఆనందంతో నిండిపోయింది.",
                        "కానీ ఆ నవ్వుల వెనుక ఆస్తి పంపకాల గురించి చిన్న చిన్న అభిప్రాయ భేదాలు మొదలయ్యాయి."
                    )
                ),
                TeluguEpisode(
                    id = "godavari_ep2",
                    storyId = "godavari_gunde_chappudu",
                    episodeNumber = 2,
                    teluguTitle = "నాన్నగారి పాత పెట్టె",
                    durationSeconds = 100,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "పెద్ద కొడుకు ఆనంద్ అనుకోకుండా తండ్రి పాత ట్రంకు పెట్టెలో ఉన్న బ్యాంకు పుస్తకాలను చూశాడు.",
                        "పిల్లల చదువుల కోసం తండ్రి చేసిన త్యాగాలు ఆ కాగితాలలో స్పష్టంగా కనిపించాయి."
                    )
                ),
                TeluguEpisode(
                    id = "godavari_ep3",
                    storyId = "godavari_gunde_chappudu",
                    episodeNumber = 3,
                    teluguTitle = "కన్నీళ్లతో కలిసిన మనసులు",
                    durationSeconds = 110,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "నిజం తెలుసుకున్న అన్నదమ్ములు తమ తప్పును గ్రహించి తండ్రి పాదాలకు నమస్కరించారు.",
                        "డబ్బు కంటే కుటుంబ ఐక్యతే గొప్ప సంపద అని అందరూ ఏకగ్రీవంగా నిర్ణయించుకున్నారు."
                    )
                ),
                TeluguEpisode(
                    id = "godavari_ep4",
                    storyId = "godavari_gunde_chappudu",
                    episodeNumber = 4,
                    teluguTitle = "కొత్త ఆరంభం",
                    durationSeconds = 115,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "ఊరిలో ఉన్న భూమిని అమ్ముకోకుండా, అక్కడే సేంద్రియ వ్యవసాయం ప్రారంభించాలని చిన్న కొడుకు ప్రతిపాదించాడు.",
                        "గోదావరి గాలిలో ఆ కుటుంబం మళ్లీ ఒకే మాటపై నిలబడింది."
                    )
                )
            )
        ),

        // 6. MOTIVATION & LIFE
        TeluguStory(
            id = "vijayam_vaipu_adugu",
            teluguTitle = "విజయం వైపు అడుగు",
            englishSubtitle = "Step Towards Victory",
            narratorTelugu = "వాయిస్: డా. రాఘవేంద్ర",
            category = StoryCategory.MOTIVATION,
            rating = 4.8f,
            playsDisplay = "2.1M",
            badgeText = "DAILY BOOST",
            isFeatured = false,
            isTrendingRank = 6,
            teluguSynopsis = "చిన్న గ్రామం నుండి సివిల్స్ ర్యాంకు సాధించిన ఒక సామాన్య విద్యార్థి ఆత్మవిశ్వాసం, క్రమశిక్షణ మరియు జీవన పాఠాల స్ఫూర్తిదాయక ఆడియో సిరీస్.",
            coverResId = R.drawable.img_cover_mythology_1796718789599,
            accentHex = 0xFF06B6D4,
            episodes = listOf(
                TeluguEpisode(
                    id = "motiv_ep1",
                    storyId = "vijayam_vaipu_adugu",
                    episodeNumber = 1,
                    teluguTitle = "ఓటమి అనేది ముగింపు కాదు",
                    durationSeconds = 85,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "జీవితంలో మనం ఎదుర్కొనే ప్రతి ఓటమి మనల్ని మరింత బలంగా మార్చే ఒక గురువు లాంటిది.",
                        "వరంగల్ సమీపంలోని చిన్న గ్రామానికి చెందిన శివ మొదటి రెండు ప్రయత్నాల్లో విఫలమయ్యాడు.",
                        "కానీ ఆ వైఫల్యాల నుండే అతను తన చదువు ప్రణాళికను పూర్తిగా మార్చుకున్నాడు."
                    )
                ),
                TeluguEpisode(
                    id = "motiv_ep2",
                    storyId = "vijayam_vaipu_adugu",
                    episodeNumber = 2,
                    teluguTitle = "ఉదయం ఐదు గంటల శక్తి",
                    durationSeconds = 95,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "ప్రతి రోజూ ఉదయం ఐదు గంటలకు నిద్రలేచి ప్రశాంతమైన వాతావరణంలో చదవడం వల్ల ఏకాగ్రత రెట్టింపు అవుతుంది.",
                        "చిన్న చిన్న అలవాట్లే పెద్ద విజయాలకు పునాది వేస్తాయి."
                    )
                ),
                TeluguEpisode(
                    id = "motiv_ep3",
                    storyId = "vijayam_vaipu_adugu",
                    episodeNumber = 3,
                    teluguTitle = "లక్ష్యం చేరుకున్న క్షణం",
                    durationSeconds = 110,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "ఫలితాలు వచ్చిన రోజు శివ పేరు టాప్ వందలో మెరిసింది.",
                        "గ్రామం మొత్తం పండుగ చేసుకుంటూ అతని పట్టుదలను అభినందించింది.",
                        "మీ కలలను ఎప్పుడూ వదులుకోవద్దు, ప్రతి రోజూ ఒక చిన్న అడుగు ముందుకు వేయండి."
                    )
                )
            )
        ),

        // 7. THRILLER #2
        TeluguStory(
            id = "cyber_valayam",
            teluguTitle = "సైబర్ వలయం",
            englishSubtitle = "The Cyber Trap",
            narratorTelugu = "వాయిస్: అర్జున్ వర్మ",
            category = StoryCategory.THRILLER,
            rating = 4.7f,
            playsDisplay = "1.9M",
            badgeText = "NEW",
            isFeatured = false,
            isTrendingRank = null,
            teluguSynopsis = "హైటెక్ సిటీలో ఒక సాఫ్ట్‌వేర్ ఇంజనీర్ అనుకోకుండా చిక్కుకున్న అంతర్జాతీయ హ్యాకర్ల వలయం నుండి ఎలా బయటపడ్డాడు?",
            coverResId = R.drawable.img_cover_thriller_1796718789337,
            accentHex = 0xFF7C3AED,
            episodes = listOf(
                TeluguEpisode(
                    id = "cyber_ep1",
                    storyId = "cyber_valayam",
                    episodeNumber = 1,
                    teluguTitle = "తెలియని ఇమెయిల్ లింక్",
                    durationSeconds = 90,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "మాదాపూర్ ఐటీ పార్క్‌లో పనిచేసే తేజకు అర్ధరాత్రి ఒక వింత కోడ్ మెసేజ్ వచ్చింది.",
                        "ఆ కోడ్ తెరవగానే తన కంపెనీ సర్వర్లన్నీ అదృశ్య హ్యాకర్ ఆధీనంలోకి వెళ్లిపోయాయి."
                    )
                ),
                TeluguEpisode(
                    id = "cyber_ep2",
                    storyId = "cyber_valayam",
                    episodeNumber = 2,
                    teluguTitle = "డార్క్ నెట్ వేట",
                    durationSeconds = 105,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "సైబర్ క్రైమ్ ఆఫీసర్ అంజలితో కలిసి తేజ డిజిటల్ ఆధారాలను వెతకడం ప్రారంభించాడు.",
                        "ప్రతి ఐపీ అడ్రస్ మరో దేశానికి మారుతూ పోలీసులకు సవాల్ విసిరింది."
                    )
                ),
                TeluguEpisode(
                    id = "cyber_ep3",
                    storyId = "cyber_valayam",
                    episodeNumber = 3,
                    teluguTitle = "కోడ్ బ్రేకర్ విజయం",
                    durationSeconds = 115,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "చివరి నిమిషంలో తేజ రాసిన రివర్స్ ఫైర్‌వాల్ హ్యాకర్ స్థావరాన్ని పట్టించింది.",
                        "కోట్లాది రూపాయల డేటా సురక్షితంగా కాపాడబడింది."
                    )
                )
            )
        ),

        // 8. HORROR #2
        TeluguStory(
            id = "amavasya_railu",
            teluguTitle = "అమావాస్య రైలు",
            englishSubtitle = "Midnight Train on Amavasya",
            narratorTelugu = "వాయిస్: సందీప్ కిరణ్",
            category = StoryCategory.HORROR,
            rating = 4.8f,
            playsDisplay = "2.4M",
            badgeText = "POPULAR",
            isFeatured = false,
            isTrendingRank = null,
            teluguSynopsis = "అమావాస్య రాత్రి పన్నెండు గంటలకు మాత్రమే ఆగే ఒక పాత రైల్వే స్టేషన్ మరియు ఆ రైలు ఎక్కిన ప్రయాణికుడి అద్భుత అనుభవం.",
            coverResId = R.drawable.img_cover_horror_1796718788362,
            accentHex = 0xFFE11D48,
            episodes = listOf(
                TeluguEpisode(
                    id = "railu_ep1",
                    storyId = "amavasya_railu",
                    episodeNumber = 1,
                    teluguTitle = "చివరి ప్లాట్‌ఫారమ్",
                    durationSeconds = 95,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "చిన్న పట్టణంలోని పాత రైల్వే స్టేషన్‌లో అమావాస్య రాత్రి నిశ్శబ్దం ఆవరించింది.",
                        "రైలు తప్పిపోయిన ప్రసాద్‌కు దూరం నుండి పాత ఆవిరి ఇంజిన్ కూత వినిపించింది."
                    )
                ),
                TeluguEpisode(
                    id = "railu_ep2",
                    storyId = "amavasya_railu",
                    episodeNumber = 2,
                    teluguTitle = "1964 నాటి టికెట్",
                    durationSeconds = 105,
                    isFreeByDefault = true,
                    teluguSegments = listOf(
                        "రైలు ఎక్కిన ప్రసాద్ చుట్టూ ఉన్న ప్రయాణికులంతా అరవై ఏళ్ల నాటి దుస్తుల్లో ఉన్నారు.",
                        "టికెట్ కలెక్టర్ ఇచ్చిన టికెట్ పై తేదీ చూసి ప్రసాద్ ఒళ్లు జలదరించింది."
                    )
                ),
                TeluguEpisode(
                    id = "railu_ep3",
                    storyId = "amavasya_railu",
                    episodeNumber = 3,
                    teluguTitle = "తెల్లవారుజామున మేలుకొలుపు",
                    durationSeconds = 115,
                    isFreeByDefault = false,
                    coinCost = 15,
                    teluguSegments = listOf(
                        "రైలు ఆగి తలుపు తెరవగానే ప్రసాద్ సురక్షితంగా తన గమ్యస్థానానికి చేరుకున్నాడు.",
                        "కానీ ఆ పాత టికెట్ ఇప్పటికీ అతని జేబులో అలాగే మిగిలి ఉంది."
                    )
                )
            )
        )
    )

    val subscriptionPlans: List<SubscriptionPlan> = listOf(
        SubscriptionPlan(
            id = "vip_annual",
            teluguTitle = "వార్షిక VIP ప్రీమియం",
            englishSubtitle = "Annual Ad-Free Pass",
            priceInr = 999,
            durationDays = 365,
            badge = "అత్యంత ప్రజాదరణ • 44% ఆదా",
            perMonthLabel = "కేవలం ₹83 / నెల",
            highlights = listOf(
                "అన్ని తెలుగు కథలు & ఎపిసోడ్‌లకు అపరిమిత యాక్సెస్",
                "100% యాడ్-ఫ్రీ (ప్రకటనలు లేని) ఆడియో అనుభవం",
                "అపరిమిత ఆఫ్‌లైన్ HD డౌన్‌లోడ్‌లు",
                "కొత్త ఎపిసోడ్‌లకు ముందస్తు యాక్సెస్"
            )
        ),
        SubscriptionPlan(
            id = "vip_quarterly",
            teluguTitle = "3 నెలల VIP ప్రీమియం",
            englishSubtitle = "Quarterly Ad-Free Pass",
            priceInr = 399,
            durationDays = 90,
            badge = "11% ఆదా",
            perMonthLabel = "₹133 / నెల",
            highlights = listOf(
                "అన్ని ప్రీమియం తెలుగు సిరీస్‌లు అన్‌లాక్",
                "యాడ్-ఫ్రీ నిరంతర శ్రవణం",
                "ఆఫ్‌లైన్ ప్లేబ్యాక్ సపోర్ట్"
            )
        ),
        SubscriptionPlan(
            id = "vip_monthly",
            teluguTitle = "నెలవారీ VIP ప్రీమియం",
            englishSubtitle = "Monthly Ad-Free Pass",
            priceInr = 149,
            durationDays = 30,
            badge = null,
            perMonthLabel = "₹149 / నెల",
            highlights = listOf(
                "అన్ని తెలుగు కథలకు 30 రోజుల యాక్సెస్",
                "యాడ్-ఫ్రీ లిజనింగ్ + ఆఫ్‌లైన్ సేవింగ్"
            )
        )
    )

    val coinPacks: List<CoinPack> = listOf(
        CoinPack(id = "coins_100", coins = 100, bonusCoins = 10, priceInr = 49, tag = "స్టార్టర్"),
        CoinPack(id = "coins_300", coins = 300, bonusCoins = 50, priceInr = 129, tag = "బెస్ట్ వాల్యూ"),
        CoinPack(id = "coins_750", coins = 750, bonusCoins = 150, priceInr = 299, tag = "సూపర్ ప్యాక్")
    )

    val initialNotifications: List<AppNotificationItem> = listOf(
        AppNotificationItem(
            id = "notif_1",
            title = "కొత్త ఎపిసోడ్ విడుదలైంది! 🔥",
            body = "చార్మినార్ ఛాయ - ఎపిసోడ్ 5 'చివరి తీర్పు' ఇప్పుడు వినడానికి సిద్ధంగా ఉంది.",
            timestampLabel = "ఇప్పుడే",
            storyId = "charminar_chaya"
        ),
        AppNotificationItem(
            id = "notif_2",
            title = "అరకు ప్రేమ గాలి • టాప్ ట్రెండింగ్ ❤️",
            body = "3.9M శ్రోతలు ఇష్టపడిన మధురమైన తెలుగు ప్రేమకథను ఆఫ్‌లైన్‌లో డౌన్‌లోడ్ చేసుకోండి.",
            timestampLabel = "2 గం. క్రితం",
            storyId = "araku_prema_gali"
        ),
        AppNotificationItem(
            id = "notif_3",
            title = "VIP ప్రీమియం & ఉచిత పాస్ ఆఫర్ 👑",
            body = "యాడ్-ఫ్రీ ప్రీమియం లేదా VIP పాస్‌వర్డ్‌తో అన్ని తెలుగు కథలను కాయిన్స్ లేకుండా వినండి.",
            timestampLabel = "నిన్న",
            storyId = null
        )
    )

    fun findStory(storyId: String): TeluguStory? = stories.firstOrNull { it.id == storyId }

    fun findEpisode(storyId: String, episodeId: String): Pair<TeluguStory, TeluguEpisode>? {
        val story = findStory(storyId) ?: return null
        val ep = story.episodes.firstOrNull { it.id == episodeId } ?: return null
        return story to ep
    }

    fun findEpisodeById(episodeId: String): Pair<TeluguStory, TeluguEpisode>? {
        for (story in stories) {
            val ep = story.episodes.firstOrNull { it.id == episodeId }
            if (ep != null) return story to ep
        }
        return null
    }
}
