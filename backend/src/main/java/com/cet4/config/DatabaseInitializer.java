package com.cet4.config;

import com.cet4.entity.Word;
import com.cet4.mapper.WordMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class DatabaseInitializer {

    @Autowired
    private WordMapper wordMapper;

    @PostConstruct
    public void init() {
        try {
            initDatabase();
            if (wordMapper.count() == 0) {
                importDefaultWords();
            }
            System.out.println("✅ 数据库初始化完成，当前词汇量: " + wordMapper.count());
        } catch (Exception e) {
            System.err.println("❌ 数据库初始化失败: " + e.getMessage());
        }
    }

    private void initDatabase() throws SQLException {
        String url = "jdbc:sqlite:./cet4.db";
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS words (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "word TEXT NOT NULL UNIQUE, " +
                    "phonetic_uk TEXT, " +
                    "phonetic_us TEXT, " +
                    "definition TEXT, " +
                    "translation TEXT, " +
                    "example TEXT, " +
                    "example_translation TEXT, " +
                    "difficulty INTEGER DEFAULT 1, " +
                    "review_count INTEGER DEFAULT 0, " +
                    "correct_count INTEGER DEFAULT 0, " +
                    "last_review_time INTEGER, " +
                    "category TEXT DEFAULT 'cet4'" +
                    ")";
            stmt.execute(sql);
        }
    }

    private void importDefaultWords() {
        List<Word> words = getCet4Words();
        for (Word word : words) {
            try {
                wordMapper.insert(word);
            } catch (Exception e) {
                // 忽略重复单词
            }
        }
    }

    // 四级核心词汇（150词）- 2026年更新版
    private List<Word> getCet4Words() {
        List<Word> words = new ArrayList<>();

        String[][] coreWords = {
                {"abandon", "/əˈbændən/", "/əˈbændən/", "v.放弃", "vt. 放弃；遗弃", "He had to abandon his car in the snow.", "他不得不在雪中弃车而去。"},
                {"ability", "/əˈbɪləti/", "/əˈbɪləti/", "n.能力", "n. 能力", "She has the ability to speak three languages.", "她会说三种语言。"},
                {"able", "/ˈeɪbl/", "/ˈeɪbl/", "adj.能够的", "adj. 能够的；有能力的", "He was able to read at the age of three.", "他三岁就能阅读了。"},
                {"about", "/əˈbaʊt/", "/əˈbaʊt/", "prep.关于", "prep. 关于；大约", "What is the book about?", "这本书是关于什么的？"},
                {"above", "/əˈbʌv/", "/əˈbʌv/", "prep.在...上面", "prep. 在...上面；超过", "The bird flew above the trees.", "鸟在树林上方飞过。"},
                {"abroad", "/əˈbrɔːd/", "/əˈbrɔːd/", "adv.在国外", "adv. 在国外；到海外", "She went abroad to study medicine.", "她出国学医。"},
                {"absence", "/ˈæbsəns/", "/ˈæbsəns/", "n.缺席", "n. 缺席；缺乏", "His absence was noted by the teacher.", "老师注意到了他的缺席。"},
                {"absolute", "/ˈæbsəluːt/", "/ˈæbsəluːt/", "adj.绝对的", "adj. 绝对的；完全的", "It is an absolute necessity.", "这是绝对必要的。"},
                {"absorb", "/əbˈzɔːb/", "/əbˈzɔːrb/", "v.吸收", "v. 吸收；吸引", "Plants absorb water from the soil.", "植物从土壤中吸收水分。"},
                {"abstract", "/ˈæbstrækt/", "/ˈæbstrækt/", "adj.抽象的", "adj. 抽象的；理论的", "The concept of beauty is abstract.", "美的概念是抽象的。"},
                {"abundant", "/əˈbʌndənt/", "/əˈbʌndənt/", "adj.丰富的", "adj. 丰富的；充裕的", "The country has abundant natural resources.", "这个国家有丰富的自然资源。"},
                {"academic", "/ˌækəˈdemɪk/", "/ˌækəˈdemɪk/", "adj.学术的", "adj. 学术的；学院的", "She has an impressive academic record.", "她有出色的学业成绩。"},
                {"accept", "/əkˈsept/", "/əkˈsept/", "v.接受", "v. 接受；承认", "Please accept my sincere apologies.", "请接受我诚挚的歉意。"},
                {"access", "/ˈækses/", "/ˈækses/", "n.进入", "n. 进入；访问；通路", "The building has wheelchair access.", "这座建筑有轮椅通道。"},
                {"accident", "/ˈæksɪdənt/", "/ˈæksɪdənt/", "n.事故", "n. 事故；意外", "There was a car accident on the highway.", "高速公路上发生了车祸。"},
                {"accompany", "/əˈkʌmpəni/", "/əˈkʌmpəni/", "v.陪伴", "v. 陪伴；伴随", "She accompanied her friend to the doctor.", "她陪朋友去看医生。"},
                {"accomplish", "/əˈkʌmplɪʃ/", "/əˈkʌmplɪʃ/", "v.完成", "v. 完成；达到", "We accomplished our mission successfully.", "我们成功完成了任务。"},
                {"according", "/əˈkɔːdɪŋ/", "/əˈkɔːrdɪŋ/", "prep.根据", "prep. 根据；按照", "According to the weather forecast, it will rain.", "根据天气预报，会有雨。"},
                {"account", "/əˈkaʊnt/", "/əˈkaʊnt/", "n.账户", "n. 账户；叙述；解释", "She opened a bank account.", "她开了个银行账户。"},
                {"accurate", "/ˈækjərət/", "/ˈækjərət/", "adj.准确的", "adj. 准确的；精确的", "The clock shows the accurate time.", "这时钟显示准确时间。"},
                {"achieve", "/əˈtʃiːv/", "/əˈtʃiːv/", "v.达到", "v. 达到；获得", "He achieved excellent results.", "他取得了优异的成绩。"},
                {"achievement", "/əˈtʃiːvmənt/", "/əˈtʃiːvmənt/", "n.成就", "n. 成就；达到", "Winning the award was a great achievement.", "获奖是很大的成就。"},
                {"acknowledge", "/əkˈnɒlɪdʒ/", "/əkˈnɑːlɪdʒ/", "v.承认", "v. 承认；答谢", "She acknowledged her mistake.", "她承认了自己的错误。"},
                {"acquire", "/əˈkwaɪər/", "/əˈkwaɪər/", "v.获得", "v. 获得；学到", "He acquired a taste for coffee.", "他养成了喝咖啡的习惯。"},
                {"across", "/əˈkrɒs/", "/əˈkrɔːs/", "prep.穿过", "prep. 穿过；跨越", "Walk across the bridge.", "走过这座桥。"},
                {"active", "/ˈæktɪv/", "/ˈæktɪv/", "adj.积极的", "adj. 积极的；活跃的", "She leads an active lifestyle.", "她过着积极的生活。"},
                {"activity", "/ækˈtɪvəti/", "/ækˈtɪvəti/", "n.活动", "n. 活动；行动", "The children enjoyed outdoor activities.", "孩子们喜欢户外活动。"},
                {"adapt", "/əˈdæpt/", "/əˈdæpt/", "v.适应", "v. 适应；改编", "It took him a while to adapt to his new school.", "他花了些时间适应新学校。"},
                {"add", "/æd/", "/æd/", "v.添加", "v. 添加；补充", "Add some sugar to the mixture.", "在混合物中加些糖。"},
                {"address", "/əˈdres/", "/əˈdres/", "n.地址", "n. 地址；演说", "Please write your address clearly.", "请清楚地写下你的地址。"},
                {"adequate", "/ˈædɪkwət/", "/ˈædɪkwət/", "adj.足够的", "adj. 足够的；适当的", "The supply is not adequate to meet the demand.", "供应不足以满足需求。"},
                {"adjust", "/əˈdʒʌst/", "/əˈdʒʌst/", "v.调整", "v. 调整；适应", "You can adjust the seat height.", "你可以调节座椅高度。"},
                {"administration", "/ədˌmɪnɪˈstreɪʃn/", "/ədˌmɪnɪˈstreɪʃn/", "n.管理", "n. 管理；行政", "She works in hospital administration.", "她在医院管理部门工作。"},
                {"admire", "/ədˈmaɪər/", "/ədˈmaɪər/", "v.钦佩", "v. 钦佩；欣赏", "I admire your courage.", "我钦佩你的勇气。"},
                {"admit", "/ədˈmɪt/", "/ədˈmɪt/", "v.承认", "v. 承认；准许进入", "He admitted his guilt.", "他承认了罪行。"},
                {"adopt", "/əˈdɒpt/", "/əˈdɑːpt/", "v.采用", "v. 采用；收养", "The committee adopted a new policy.", "委员会采用了新政策。"},
                {"adult", "/ˈædʌlt/", "/əˈdʌlt/", "n.成年人", "n. 成年人", "This movie is for adults only.", "这部电影只供成年人观看。"},
                {"advance", "/ədˈvɑːns/", "/ədˈvæns/", "v.前进", "v. 前进；推进", "The army advanced towards the city.", "军队向城市推进。"},
                {"advantage", "/ədˈvɑːntɪdʒ/", "/ədˈvæntɪdʒ/", "n.优势", "n. 优势；好处", "There are many advantages to living in the city.", "住在城市有很多好处。"},
                {"adventure", "/ədˈventʃər/", "/ədˈventʃər/", "n.冒险", "n. 冒险；奇遇", "Their journey was a great adventure.", "他们的旅行是一次很棒的冒险。"},
                {"advertise", "/ˈædvətaɪz/", "/ˈædvərtaɪz/", "v.做广告", "v. 做广告；宣传", "They advertised their products on TV.", "他们在电视上做产品广告。"},
                {"advice", "/ədˈvaɪs/", "/ədˈvaɪs/", "n.建议", "n. 建议；劝告", "Can you give me some advice?", "你能给我一些建议吗？"},
                {"advise", "/ədˈvaɪz/", "/ədˈvaɪz/", "v.建议", "v. 建议；劝告", "I would advise you to wait.", "我建议你等一等。"},
                {"affect", "/əˈfekt/", "/əˈfekt/", "v.影响", "v. 影响；感染", "The weather will affect our plans.", "天气会影响我们的计划。"},
                {"afford", "/əˈfɔːd/", "/əˈfɔːrd/", "v.负担得起", "v. 负担得起；提供", "I can't afford a new car.", "我买不起新车。"},
                {"afraid", "/əˈfreɪd/", "/əˈfreɪd/", "adj.害怕的", "adj. 害怕的；担心的", "She is afraid of heights.", "她恐高。"},
                {"after", "/ˈɑːftər/", "/ˈæftər/", "prep.在...之后", "prep. 在...之后", "We'll go after lunch.", "我们午饭后去。"},
                {"afternoon", "/ˌɑːftəˈnuːn/", "/ˌæftərˈnuːn/", "n.下午", "n. 下午", "I'll see you this afternoon.", "今天下午见。"},
                {"again", "/əˈɡen/", "/əˈɡen/", "adv.再次", "adv. 再一次；又", "Please try again.", "请再试一次。"},
                {"against", "/əˈɡenst/", "/əˈɡenst/", "prep.反对", "prep. 反对；靠着", "He leaned against the wall.", "他靠着墙。"},
                {"age", "/eɪdʒ/", "/eɪdʒ/", "n.年龄", "n. 年龄；时代", "What is your age?", "你多大了？"},
                {"agency", "/ˈeɪdʒənsi/", "/ˈeɪdʒənsi/", "n.代理", "n. 代理；机构", "She works for a travel agency.", "她在旅行社工作。"},
                {"agent", "/ˈeɪdʒənt/", "/ˈeɪdʒənt/", "n.代理人", "n. 代理人；特工", "He is an insurance agent.", "他是保险代理人。"},
                {"agree", "/əˈɡriː/", "/əˈɡriː/", "v.同意", "v. 同意；赞同", "I agree with your opinion.", "我同意你的观点。"},
                {"agreement", "/əˈɡriːmənt/", "/əˈɡriːmənt/", "n.协议", "n. 协议；同意", "We reached an agreement on the price.", "我们在价格上达成了协议。"},
                {"ahead", "/əˈhed/", "/əˈhed/", "adv.在前面", "adv. 在前面；向前", "Go straight ahead.", "一直往前走。"},
                {"aid", "/eɪd/", "/eɪd/", "n.帮助", "n. 帮助；援助", "First aid is important in emergencies.", "急救在紧急情况下很重要。"},
                {"aim", "/eɪm/", "/eɪm/", "v.瞄准", "v. 瞄准；致力于", "We aim to finish by Friday.", "我们的目标是周五前完成。"},
                {"air", "/eər/", "/er/", "n.空气", "n. 空气；天空", "The air was fresh and clean.", "空气清新干净。"},
                {"aircraft", "/ˈeəkrɑːft/", "/ˈerkræft/", "n.飞机", "n. 飞机", "The aircraft landed safely.", "飞机安全降落。"},
                {"airport", "/ˈeəpɔːt/", "/ˈerpɔːrt/", "n.机场", "n. 机场", "We arrived at the airport early.", "我们早早到了机场。"},
                {"alarm", "/əˈlɑːm/", "/əˈlɑːrm/", "n.警报", "n. 警报；惊恐", "The alarm went off at 6 AM.", "闹钟6点响了。"},
                {"album", "/ˈælbəm/", "/ˈælbəm/", "n.专辑", "n. 专辑；相册", "This is their latest album.", "这是他们的最新专辑。"},
                {"alcohol", "/ˈælkəhɒl/", "/ˈælkəhɔːl/", "n.酒精", "n. 酒精；酒", "The drink contains no alcohol.", "这种饮料不含酒精。"},
                {"alike", "/əˈlaɪk/", "/əˈlaɪk/", "adj.相似的", "adj. 相似的；同样的", "The two sisters look alike.", "两姐妹长得很像。"},
                {"alive", "/əˈlaɪv/", "/əˈlaɪv/", "adj.活着的", "adj. 活着的；有活力的", "Is she still alive?", "她还活着吗？"},
                {"allow", "/əˈlaʊ/", "/əˈlaʊ/", "v.允许", "v. 允许；准许", "Smoking is not allowed here.", "这里不允许吸烟。"},
                {"almost", "/ˈɔːlməʊst/", "/ˈɔːlmoʊst/", "adv.几乎", "adv. 几乎；差不多", "It's almost time to go.", "差不多该走了。"},
                {"alone", "/əˈləʊn/", "/əˈloʊn/", "adj.单独的", "adj. 单独的；孤独的", "She lives alone.", "她独自生活。"},
                {"along", "/əˈlɒŋ/", "/əˈlɔːŋ/", "prep.沿着", "prep. 沿着；向前", "Walk along this road.", "沿着这条路走。"},
                {"already", "/ɔːlˈredi/", "/ɔːlˈredi/", "adv.已经", "adv. 已经；早已", "I've already finished my homework.", "我已经完成作业了。"},
                {"also", "/ˈɔːlsəʊ/", "/ˈɔːlsoʊ/", "adv.也", "adv. 也；同样", "She also likes reading.", "她也喜欢阅读。"},
                {"alter", "/ˈɔːltər/", "/ˈɔːltər/", "v.改变", "v. 改变；修改", "You can alter your clothes.", "你可以修改你的衣服。"},
                {"alternative", "/ɔːlˈtɜːnətɪv/", "/ɔːlˈtɜːrnətɪv/", "adj.替代的", "adj. 替代的；选择性的", "Is there an alternative route?", "有别的路线吗？"},
                {"although", "/ɔːlˈðəʊ/", "/ɔːlˈðoʊ/", "conj.虽然", "conj. 虽然；尽管", "Although it rained, we went out.", "虽然下雨了，我们还是出去了。"},
                {"always", "/ˈɔːlweɪz/", "/ˈɔːlweɪz/", "adv.总是", "adv. 总是；永远", "She is always happy.", "她总是很开心。"},
                {"amaze", "/əˈmeɪz/", "/əˈmeɪz/", "v.使惊奇", "v. 使惊奇；使惊叹", "Her talent never ceases to amaze me.", "她的才华总是让我惊叹。"},
                {"ambition", "/æmˈbɪʃn/", "/æmˈbɪʃn/", "n.雄心", "n. 雄心；抱负", "His ambition is to become a doctor.", "他的理想是成为一名医生。"},
                {"ambulance", "/ˈæmbjələns/", "/ˈæmbjələns/", "n.救护车", "n. 救护车", "Call an ambulance immediately!", "快叫救护车！"},
                {"among", "/əˈmʌŋ/", "/əˈmʌŋ/", "prep.在...之中", "prep. 在...之中", "She was among friends.", "她在朋友当中。"},
                {"amount", "/əˈmaʊnt/", "/əˈmaʊnt/", "n.数量", "n. 数量；总额", "A large amount of money was stolen.", "大量金钱被盗。"},
                {"amuse", "/əˈmjuːz/", "/əˈmjuːz/", "v.使愉快", "v. 使愉快；逗笑", "The clown amused the children.", "小丑逗孩子们开心。"},
                {"analyze", "/ˈænəlaɪz/", "/ˈænəlaɪz/", "v.分析", "v. 分析；解析", "We need to analyze the data carefully.", "我们需要仔细分析数据。"},
                {"ancient", "/ˈeɪnʃənt/", "/ˈeɪnʃənt/", "adj.古代的", "adj. 古代的；古老的", "They visited an ancient temple.", "他们参观了一座古庙。"},
                {"anger", "/ˈæŋɡər/", "/ˈæŋɡər/", "n.愤怒", "n. 愤怒；怒火", "He could not hide his anger.", "他无法隐藏愤怒。"},
                {"angry", "/ˈæŋɡri/", "/ˈæŋɡri/", "adj.生气的", "adj. 生气的；愤怒的", "She was angry with him.", "她生他的气。"},
                {"animal", "/ˈænɪml/", "/ˈænɪml/", "n.动物", "n. 动物", "Dogs are domestic animals.", "狗是家养动物。"},
                {"announce", "/əˈnaʊns/", "/əˈnaʊns/", "v.宣布", "v. 宣布；通知", "They announced their engagement.", "他们宣布订婚了。"},
                {"annoy", "/əˈnɔɪ/", "/əˈnɔɪ/", "v.使烦恼", "v. 使烦恼；打扰", "His constant complaints annoy me.", "他不断的抱怨让我很烦。"},
                {"annual", "/ˈænjuəl/", "/ˈænjuəl/", "adj.每年的", "adj. 每年的；年度的", "It's our annual meeting.", "这是我们的年度会议。"},
                {"another", "/əˈnʌðər/", "/əˈnʌðər/", "adj.另一个", "adj. 另一个；再一个", "Would you like another cup of tea?", "你想再喝杯茶吗？"},
                {"answer", "/ˈɑːnsər/", "/ˈænsər/", "v.回答", "v. 回答；答复", "Please answer my question.", "请回答我的问题。"},
                {"anxiety", "/æŋˈzaɪəti/", "/æŋˈzaɪəti/", "n.焦虑", "n. 焦虑；担心", "She felt great anxiety before the exam.", "考试前她非常焦虑。"},
                {"anxious", "/ˈæŋkʃəs/", "/ˈæŋkʃəs/", "adj.焦虑的", "adj. 焦虑的；担心的", "I'm anxious about the results.", "我担心结果。"},
                {"any", "/ˈeni/", "/ˈeni/", "adj.任何", "adj. 任何；任一的", "You can come at any time.", "你随时可以来。"},
                {"anything", "/ˈeniθɪŋ/", "/ˈeniθɪŋ/", "pron.任何事", "pron. 任何事", "You can buy anything you want.", "你可以买任何你想要的东西。"},
                {"anyway", "/ˈeniweɪ/", "/ˈeniweɪ/", "adv.无论如何", "adv. 无论如何；反正", "I'll go anyway.", "无论如何我都会去。"},
                {"anywhere", "/ˈeniweər/", "/ˈeniwer/", "adv.在任何地方", "adv. 在任何地方", "You can sit anywhere you like.", "你可以坐任何你想坐的地方。"},
                {"apart", "/əˈpɑːt/", "/əˈpɑːrt/", "adv.分开地", "adv. 分开地；相距", "The two houses are far apart.", "两栋房子相距很远。"},
                {"apartment", "/əˈpɑːtmənt/", "/əˈpɑːrtmənt/", "n.公寓", "n. 公寓；房间", "She lives in a small apartment.", "她住在一间小公寓里。"},
                {"apologize", "/əˈpɒlədʒaɪz/", "/əˈpɑːlədʒaɪz/", "v.道歉", "v. 道歉；谢罪", "I apologize for being late.", "我为迟到道歉。"},
                {"apparent", "/əˈpærənt/", "/əˈpærənt/", "adj.明显的", "adj. 明显的；表面上的", "It was apparent that she was upset.", "很明显她很不高兴。"},
                {"appeal", "/əˈpiːl/", "/əˈpiːl/", "v.吸引", "v. 吸引；呼吁", "The idea appeals to me.", "这个想法吸引了我。"},
                {"appear", "/əˈpɪər/", "/əˈpɪr/", "v.出现", "v. 出现；显得", "A figure appeared in the distance.", "远处出现了一个人影。"},
                {"appearance", "/əˈpɪərəns/", "/əˈpɪrəns/", "n.外观", "n. 外观；出现", "Don't judge by appearances.", "不要以貌取人。"},
                {"appetite", "/ˈæpɪtaɪt/", "/ˈæpɪtaɪt/", "n.食欲", "n. 食欲；胃口", "The walk gave me an appetite.", "散步让我有了胃口。"},
                {"applaud", "/əˈplɔːd/", "/əˈplɔːd/", "v.鼓掌", "v. 鼓掌；称赞", "The audience applauded loudly.", "观众热烈鼓掌。"},
                {"apple", "/ˈæpl/", "/ˈæpl/", "n.苹果", "n. 苹果", "An apple a day keeps the doctor away.", "一天一苹果，医生远离我。"},
                {"application", "/ˌæplɪˈkeɪʃn/", "/ˌæplɪˈkeɪʃn/", "n.申请", "n. 申请；应用", "I sent in my job application.", "我提交了工作申请。"},
                {"apply", "/əˈplaɪ/", "/əˈplaɪ/", "v.申请", "v. 申请；应用", "I applied for the job.", "我申请了这份工作。"},
                {"appoint", "/əˈpɔɪnt/", "/əˈpɔɪnt/", "v.任命", "v. 任命；指定", "They appointed him as manager.", "他们任命他为经理。"},
                {"appointment", "/əˈpɔɪntmənt/", "/əˈpɔɪntmənt/", "n.约会", "n. 约会；任命", "I have a doctor appointment.", "我和医生有预约。"},
                {"appreciate", "/əˈpriːʃieɪt/", "/əˈpriːʃieɪt/", "v.感激", "v. 感激；欣赏", "I appreciate your help.", "感谢你的帮助。"},
                {"approach", "/əˈprəʊtʃ/", "/əˈproʊtʃ/", "v.接近", "v. 接近；靠近", "Winter is approaching.", "冬天快到了。"},
                {"appropriate", "/əˈprəʊpriət/", "/əˈproʊpriət/", "adj.适当的", "adj. 适当的；合适的", "Wear appropriate clothing.", "穿合适的衣服。"},
                {"approve", "/əˈpruːv/", "/əˈpruːv/", "v.批准", "v. 批准；认可", "The committee approved the plan.", "委员会批准了这个计划。"},
                {"approximate", "/əˈprɒksɪmət/", "/əˈprɑːksɪmət/", "adj.大约的", "adj. 大约的；接近的", "What is the approximate cost?", "大概费用是多少？"},
                {"architect", "/ˈɑːkɪtekt/", "/ˈɑːrkɪtekt/", "n.建筑师", "n. 建筑师", "The architect designed a modern building.", "建筑师设计了一座现代建筑。"},
                {"area", "/ˈeəriə/", "/ˈeriə/", "n.地区", "n. 地区；面积", "This is a residential area.", "这是住宅区。"},
                {"argue", "/ˈɑːɡjuː/", "/ˈɑːrɡjuː/", "v.争论", "v. 争论；辩论", "They argued about politics.", "他们争论政治问题。"},
                {"argument", "/ˈɑːɡjumənt/", "/ˈɑːrɡjumənt/", "n.争论", "n. 争论；论据", "They had an argument yesterday.", "昨天他们吵架了。"},
                {"arise", "/əˈraɪz/", "/əˈraɪz/", "v.出现", "v. 出现；产生", "Problems arose after the meeting.", "会议后出现了问题。"},
                {"arm", "/ɑːm/", "/ɑːrm/", "n.手臂", "n. 手臂；武器", "She held the baby in her arms.", "她把宝宝抱在怀里。"},
                {"army", "/ˈɑːmi/", "/ˈɑːrmi/", "n.军队", "n. 军队；大批", "He joined the army last year.", "去年他参军了。"},
                {"around", "/əˈraʊnd/", "/əˈraʊnd/", "prep.在周围", "prep. 在周围；大约", "The earth moves around the sun.", "地球绕着太阳转。"},
                {"arrange", "/əˈreɪndʒ/", "/əˈreɪndʒ/", "v.安排", "v. 安排；整理", "I'll arrange a meeting.", "我来安排一个会议。"},
                {"arrangement", "/əˈreɪndʒmənt/", "/əˈreɪndʒmənt/", "n.安排", "n. 安排；整理", "They made arrangements for the wedding.", "他们为婚礼做了安排。"},
                {"arrest", "/əˈrest/", "/əˈrest/", "v.逮捕", "v. 逮捕；阻止", "The police arrested the suspect.", "警察逮捕了嫌疑人。"},
                {"arrival", "/əˈraɪvl/", "/əˈraɪvl/", "n.到达", "n. 到达；到来", "We waited for his arrival.", "我们等待他的到来。"},
                {"arrive", "/əˈraɪv/", "/əˈraɪv/", "v.到达", "v. 到达；到来", "What time does the train arrive?", "火车什么时候到？"},
                {"article", "/ˈɑːtɪkl/", "/ˈɑːrtɪkl/", "n.文章", "n. 文章；物品", "She wrote an article for the newspaper.", "她为报纸写了一篇文章。"},
                {"artificial", "/ˌɑːtɪˈfɪʃl/", "/ˌɑːrtɪˈfɪʃl/", "adj.人工的", "adj. 人工的；人造的", "These flowers are artificial.", "这些花是假花。"},
                {"artist", "/ˈɑːtɪst/", "/ˈɑːrtɪst/", "n.艺术家", "n. 艺术家", "He is a famous artist.", "他是一位著名艺术家。"},
                {"aside", "/əˈsaɪd/", "/əˈsaɪd/", "adv.在一边", "adv. 在一边；到旁边", "He stepped aside to let me pass.", "他走到一边让我过去。"},
                {"ask", "/ɑːsk/", "/æsk/", "v.问", "v. 问；请求", "May I ask you a question?", "我可以问你一个问题吗？"},
                {"asleep", "/əˈsliːp/", "/əˈsliːp/", "adj.睡着的", "adj. 睡着的", "The baby is asleep.", "宝宝睡着了。"},
                {"aspect", "/ˈæspekt/", "/ˈæspekt/", "n.方面", "n. 方面；外观", "We discussed every aspect of the plan.", "我们讨论了计划的各个方面。"},
                {"assemble", "/əˈsembl/", "/əˈsembl/", "v.组装", "v. 集合；组装", "They assembled the furniture themselves.", "他们自己组装家具。"},
                {"assess", "/əˈses/", "/əˈses/", "v.评估", "v. 评估；估价", "We need to assess the situation.", "我们需要评估情况。"},
                {"assign", "/əˈsaɪn/", "/əˈsaɪn/", "v.分配", "v. 分配；指派", "The teacher assigned homework.", "老师布置了作业。"},
                {"assist", "/əˈsɪst/", "/əˈsɪst/", "v.帮助", "v. 帮助；协助", "Can you assist me with this task?", "你能帮我完成这个任务吗？"},
                {"assistance", "/əˈsɪstəns/", "/əˈsɪstəns/", "n.帮助", "n. 帮助；援助", "Thank you for your assistance.", "感谢你的帮助。"},
                {"associate", "/əˈsəʊʃieɪt/", "/əˈsoʊʃieɪt/", "v.联系", "v. 联系；联想", "I associate this song with summer.", "这首歌让我联想到夏天。"},
                {"association", "/əˌsəʊsiˈeɪʃn/", "/əˌsoʊsiˈeɪʃn/", "n.协会", "n. 协会；联系", "She is a member of the association.", "她是这个协会的成员。"},
                {"assume", "/əˈsjuːm/", "/əˈsuːm/", "v.假设", "v. 假设；承担", "Let's assume this is true.", "让我们假设这是真的。"},
                {"assure", "/əˈʃɔːr/", "/əˈʃʊr/", "v.确保", "v. 确保；保证", "I can assure you of our support.", "我可以向你保证我们的支持。"},
                {"astonish", "/əˈstɒnɪʃ/", "/əˈstɑːnɪʃ/", "v.使惊讶", "v. 使惊讶；使震惊", "The news astonished everyone.", "这个消息让所有人震惊。"},
                {"athlete", "/ˈæθliːt/", "/ˈæθliːt/", "n.运动员", "n. 运动员", "He is a professional athlete.", "他是一名职业运动员。"},
                {"atmosphere", "/ˈætməsfɪər/", "/ˈætməsfɪr/", "n.大气", "n. 大气；气氛", "The atmosphere was very friendly.", "气氛非常友好。"},
                {"attach", "/əˈtætʃ/", "/əˈtætʃ/", "v.附上", "v. 附上；系上", "Please attach the file to the email.", "请把文件附加到邮件中。"},
                {"attack", "/əˈtæk/", "/əˈtæk/", "v.攻击", "v. 攻击；袭击", "The army attacked at dawn.", "军队在黎明时发动了攻击。"},
                {"attain", "/əˈteɪn/", "/əˈteɪn/", "v.达到", "v. 达到；获得", "She attained her goal.", "她达到了目标。"},
                {"attempt", "/əˈtempt/", "/əˈtempt/", "v.尝试", "v. 尝试；试图", "He attempted to climb the mountain.", "他尝试爬那座山。"},
                {"attend", "/əˈtend/", "/əˈtend/", "v.参加", "v. 参加；照顾", "I will attend the meeting tomorrow.", "我将参加明天的会议。"},
        };
        return words;
    }
}