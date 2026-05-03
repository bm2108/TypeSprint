package edu.rit.bm9955.typesprint

object TypingTextRepository {

    fun getTextForDifficulty(difficulty: String, language: AppLanguage): String {
        val options = when (language) {
            AppLanguage.EN -> when (difficulty.lowercase()) {
                "easy" -> easyTextsEn
                "medium" -> mediumTextsEn
                "hard" -> hardTextsEn
                else -> mediumTextsEn
            }

            AppLanguage.HR -> when (difficulty.lowercase()) {
                "easy" -> easyTextsHr
                "medium" -> mediumTextsHr
                "hard" -> hardTextsHr
                else -> mediumTextsHr
            }
        }

        return options.random()
    }

    private val easyTextsEn = listOf(
        "The sun was warm and bright. The sky was blue and clear. A small dog ran on the grass. The dog was happy and fast. Children played in the park. They laughed and ran around. A bird sat in a tree. The bird sang a soft song. The wind was slow and calm. The day felt nice and easy. The sun stayed high in the sky. The grass moved a little in the wind. The dog came back and sat down. The children kept playing their game. No one was in a rush. Everything felt slow and good. The air was clean and cool. It was a simple day. It was a good day. It was a day to smile and rest.",
        "Anna woke up early in the morning. She got out of bed and made her food. She packed her lunch in a small bag. She filled her water bottle with cold water. She put on her shoes and left her home. The street was quiet and still. The shops were closed but starting to open. A few people walked by slowly. Anna liked this time of day. It was calm and nice. She walked step by step to class. She did not rush at all. She looked at the sky and the road. She felt ready and happy. When she got there, she sat down and smiled. It was a good start to her day.",
        "A blue boat sat near the shore. The water moved up and down. Small waves touched the sand. Two people sat close by. They talked in a soft voice. They spoke about summer days. They wanted to travel and see new places. They wanted to read more books. They wanted to relax and smile more. The beach was quiet and wide. The sun was warm on their skin. The wind was soft and light. Time felt slow and easy. They stayed there for a long time. They watched the water and the sky. It was a calm and simple moment. It felt nice to just sit and be."
    )

    private val mediumTextsEn = listOf(
        "Typing speed improves most when practice is steady, intentional, and consistent over time. Short daily sessions often outperform occasional long ones, especially when attention is focused and distractions are limited. Proper posture, relaxed hands, and mindful correction of mistakes all contribute to long-term improvement. Instead of rushing for speed, many learners benefit from slowing down, building accuracy first, and allowing speed to develop naturally. Over time, this approach reduces frustration and creates a smoother, more sustainable learning experience that encourages continued progress.",
        "Many students assume that productivity depends entirely on motivation; however, environment plays an equally important role. A clean workspace, fewer interruptions, and clearly defined goals can significantly reduce resistance when starting a task. Once momentum builds, even complex or intimidating work begins to feel manageable. Small habits, such as organizing materials beforehand or setting time limits, can create structure and reduce decision fatigue. Ultimately, productivity is not just about willpower, but about designing conditions that make focused work easier to begin and maintain.",
        "Digital tools can be incredibly useful, yet they often introduce unnecessary noise when used without clear intention. Constant notifications divide attention into smaller fragments, making deep, uninterrupted work increasingly difficult. People who manage their time effectively tend to establish routines that protect their focus, limit distractions, and incorporate regular breaks. By setting boundaries around technology use, they create space for sustained concentration. In doing so, they are able to produce higher-quality work while maintaining a healthier balance between effort and recovery."
    )

    private val hardTextsEn = listOf(
        "Modern software endeavors seldom triumph through technical prowess alone; rather, they demand a delicate orchestration of communication, foresight, revision, and disciplined execution. When participants neglect to articulate requirements with precision at the outset, even the most elegant implementations may wander astray, diverging subtly yet significantly from the intended purpose. Such misalignment breeds inefficiency, necessitating rework that is both costly and dispiriting. Thus, clarity at the inception of a project is not merely beneficial, but essential, for it anchors the entire undertaking in shared understanding and deliberate intent.",
        "Though technology grants humanity unprecedented access to information, it does not, in itself, cultivate wisdom or sound judgment. The discerning mind must engage in comparison, interpretation, and restraint, particularly when persuasive claims present themselves with unwarranted confidence. To accept information without scrutiny is to surrender agency; to question, verify, and reflect is to reclaim it. In an age abundant with data yet scarce in discernment, the capacity to pause, to examine evidence, and to challenge assumptions stands as a defining mark of intellectual maturity.",
        "Consistent progress is often overshadowed by the allure of dramatic transformation, yet true mastery emerges from repeated, unremarkable effort sustained over time. The musician who rehearses scales, the athlete who refines fundamental movements, and the programmer who revisits foundational concepts all partake in this quiet discipline. Each individual session may appear insignificant in isolation; however, their cumulative effect is profound. Through persistence and deliberate practice, these modest repetitions converge, shaping competence into excellence, and transforming ordinary dedication into extraordinary achievement."
    )

    private val easyTextsHr = listOf(
        "Sunce je bilo toplo i sjajno. Nebo je bilo plavo i vedro. Mali pas trčao je po travi. Pas je bio sretan i brz. Djeca su se igrala u parku. Smijala su se i trčala uokolo. Ptica je sjedila na stablu. Ptica je pjevala tihu pjesmu. Vjetar je bio lagan i miran. Dan je bio ugodan i jednostavan. Sunce je ostalo visoko na nebu. Trava se malo pomicala na vjetru. Pas se vratio i sjeo. Djeca su nastavila svoju igru. Nitko nije žurio. Sve je djelovalo mirno i dobro. Zrak je bio čist i svjež. Bio je to jednostavan dan. Bio je to lijep dan. Bio je to dan za osmijeh i odmor.",
        "Ana se probudila rano ujutro. Ustala je iz kreveta i pripremila hranu. Spakirala je ručak u malu torbu. Napunila je bocu hladnom vodom. Obula je cipele i izašla iz kuće. Ulica je bila tiha i mirna. Trgovine su bile zatvorene, ali su se počele otvarati. Nekoliko ljudi polako je prolazilo. Ana je voljela to doba dana. Bilo je mirno i ugodno. Korak po korak hodala je do nastave. Uopće nije žurila. Gledala je nebo i cestu. Osjećala se spremno i sretno. Kad je stigla, sjela je i nasmijala se. Bio je to dobar početak dana.",
        "Plavi brod stajao je uz obalu. Voda se gibala gore dolje. Mali valovi dodirivali su pijesak. Dvoje ljudi sjedilo je blizu. Razgovarali su tihim glasom. Govorili su o ljetnim danima. Željeli su putovati i vidjeti nova mjesta. Željeli su čitati više knjiga. Željeli su se više odmarati i češće smijati. Plaža je bila tiha i široka. Sunce im je grijalo kožu. Vjetar je bio blag i lagan. Vrijeme je prolazilo sporo i mirno. Ostali su tamo dugo. Gledali su vodu i nebo. Bio je to miran i jednostavan trenutak. Bilo je lijepo samo sjediti i biti tamo."
    )

    private val mediumTextsHr = listOf(
        "Brzina tipkanja najviše se poboljšava kada je vježba redovita, namjerna i dosljedna tijekom vremena. Kratke dnevne vježbe često daju bolje rezultate od povremenih dugih sesija, posebno kada je pažnja usmjerena i kada ima manje ometanja. Pravilno držanje, opuštene ruke i svjesno ispravljanje pogrešaka pridonose dugoročnom napretku. Umjesto da žure za brzinom, mnogim korisnicima više koristi da prvo izgrade točnost, a da se brzina razvije prirodno. S vremenom takav pristup smanjuje frustraciju i stvara stabilnije iskustvo učenja koje potiče daljnji napredak.",
        "Mnogi studenti pretpostavljaju da produktivnost u potpunosti ovisi o motivaciji, no okruženje ima jednako važnu ulogu. Uredan radni prostor, manje prekida i jasno postavljeni ciljevi mogu znatno smanjiti otpor pri započinjanju zadatka. Kada se jednom stvori zamah, čak i složen ili zastrašujući posao počinje djelovati izvedivo. Male navike, poput pripreme materijala unaprijed ili postavljanja vremenskih ograničenja, mogu stvoriti strukturu i smanjiti umor od donošenja odluka. Na kraju, produktivnost nije samo stvar volje, nego i stvaranja uvjeta koji olakšavaju početak i održavanje usredotočenog rada.",
        "Digitalni alati mogu biti vrlo korisni, ali često stvaraju nepotrebnu buku kada se koriste bez jasne namjere. Stalne obavijesti dijele pažnju na male dijelove i otežavaju dubok, neprekinut rad. Ljudi koji dobro upravljaju svojim vremenom obično stvaraju rutine koje štite njihov fokus, ograničavaju ometanja i uključuju redovite pauze. Postavljanjem granica oko korištenja tehnologije stvaraju prostor za dulju koncentraciju. Tako mogu proizvoditi kvalitetniji rad i pritom održavati zdraviju ravnotežu između truda i oporavka."
    )

    private val hardTextsHr = listOf(
        "Suvremeni softverski projekti rijetko uspijevaju samo zahvaljujući tehničkoj vještini; mnogo češće zahtijevaju pažljivo usklađivanje komunikacije, predviđanja, dorade i disciplinirane provedbe. Kada sudionici na početku ne izraze zahtjeve dovoljno precizno, čak i najelegantnija rješenja mogu skrenuti s pravog smjera i postupno se udaljiti od izvorne namjene. Takvo neslaganje stvara neučinkovitost i potrebu za doradama koje su i skupe i obeshrabrujuće. Zato jasnoća na početku projekta nije samo korisna, nego nužna, jer cijeli proces usidruje u zajedničkom razumijevanju i promišljenoj namjeri.",
        "Iako tehnologija čovječanstvu pruža dosad nezabilježen pristup informacijama, ona sama po sebi ne razvija mudrost ni ispravno prosuđivanje. Razborit um mora uspoređivati, tumačiti i biti suzdržan, posebno kada se uvjerljive tvrdnje iznose s neopravdanom sigurnošću. Prihvatiti informaciju bez provjere znači prepustiti vlastitu prosudbu drugima; propitivati, provjeravati i promišljati znači vratiti tu kontrolu sebi. U vremenu obilja podataka, ali oskudice razboritosti, sposobnost da se zastane, ispita dokaz i preispitaju pretpostavke ostaje jasan znak intelektualne zrelosti.",
        "Dosljedan napredak često ostaje u sjeni privlačnosti dramatične promjene, no pravo se majstorstvo razvija kroz ponavljan, naizgled neupadljiv trud koji se održava kroz vrijeme. Glazbenik koji vježba ljestvice, sportaš koji usavršava osnovne pokrete i programer koji se vraća temeljnim konceptima svi sudjeluju u toj tihoj disciplini. Svaka pojedina sesija može djelovati beznačajno kada se promatra odvojeno, ali njihov je zajednički učinak dubok. Kroz upornost i promišljenu vježbu ta se skromna ponavljanja spajaju, oblikujući sposobnost u izvrsnost i pretvarajući običnu predanost u izvanredno postignuće."
    )
}