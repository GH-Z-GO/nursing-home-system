package com.cet4.config;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.Word;
import com.cet4.mapper.WordMapper;
import com.cet4.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate; // 引入 JdbcTemplate 执行原生 SQL
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer  implements CommandLineRunner {

    @Autowired
    private WordMapper wordMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate; // 注入 JdbcTemplate 用于执行建表 SQL
    @Autowired
    private WordService wordService; // ✅ 直接注入 Service，不要自己 new

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🔍 检查数据库表结构...");

        // ✅ 第一步：确保表存在 (如果不存在则创建)
        createTableIfNotExists();

        System.out.println("🔍 检查是否有数据...");
        // 第二步：检查数据量
        int count = wordMapper.getTotalCount();

        if (count > 0) {
            System.out.println("✅ 数据库已有 " + count + " 条数据，跳过初始化。");
            return;
        }

        System.out.println("⏳ 开始加载四级词汇数据...");
        List<Word> words = loadCET4Words();

        if (words.isEmpty()) {
            System.out.println("⚠️ 未加载到任何数据，初始化取消。");
            return;
        }

        System.out.println("🚀 开始逐个导入 " + words.size() + " 条数据...");

        int successCount = 0;
        int failCount = 0;

//        for (Word word : words) {
//            try {
//                // ✅ 直接使用注入的 Mapper 进行插入，绝对安全，不会报泛型错误
//                int rows = wordMapper.insert(word);
//                if (rows > 0) {
//                    successCount++;
//                } else {
//                    failCount++;
//                }
//            } catch (Exception e) {
//                failCount++;
//                System.err.println("❌ 插入失败: " + word.getWordText() + " - " + e.getMessage());
//            }
//        }
        for (Word word : words) {
            try {
                // ✅ 直接使用 JDBC 模板插入，完全绕过 MyBatis Mapper
                String sql = "INSERT INTO word (word_text, meaning, category, is_core, frequency, variation) VALUES (?, ?, ?, ?, ?, ?)";

                jdbcTemplate.update(sql,
                        word.getWordText(),
                        word.getMeaning(),
                        word.getCategory(),
                        word.getIsCore(),
                        word.getFrequency(),
                        word.getVariation()
                );
                successCount++;
            } catch (Exception e) {
                failCount++;
                System.err.println("❌ 插入失败: " + word.getWordText() + " - " + e.getMessage());
            }
        }

        if (failCount == 0) {
            System.out.println("✅ 成功导入 " + successCount + " 个四级词汇！");
        } else {
            System.out.println("⚠️ 导入完成。成功: " + successCount + ", 失败: " + failCount);
        }
    }

    /**
     * 如果表不存在，则创建 word 表
     */
    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS word (" +
                        "   id INTEGER PRIMARY KEY AUTOINCREMENT, " +  // 主键自增
                        "   word_text VARCHAR(100) NOT NULL, " +       // 单词文本 (根据你的实体类字段调整)
                        "   meaning TEXT, " +                          // 释义
                        "   category VARCHAR(50), " +                  // 类别
                        "   is_core INTEGER DEFAULT 0, " +             // 是否核心词 (1是0否)
                        "   frequency INTEGER DEFAULT 0, " +           // 频率
                        "   variation VARCHAR(100), " +                // 变形
                        "   created_time DATETIME DEFAULT CURRENT_TIMESTAMP " +
                        ")";

        try {
            jdbcTemplate.execute(sql);
            System.out.println("✅ 表结构检查完成 (word 表已就绪)。");
        } catch (Exception e) {
            System.err.println("❌ 创建表失败: " + e.getMessage());
            throw e;
        }
    }
    
    private List<Word> loadCET4Words() {
        List<Word> words = new ArrayList<>();
        
        String[][] vocabData = {
                {"abandon", "/əˈbændən/", "/əˈbændən/", "v. 放弃，遗弃", "放弃，遗弃", "He had to abandon his car in the snow.", "他不得不把车弃置在雪地里。", "核心词"},
                {"ability", "/əˈbɪləti/", "/əˈbɪləti/", "n. 能力", "能力，才能", "She has the ability to speak three languages.", "她会说三种语言。", "核心词"},
                {"able", "/ˈeɪbl/", "/ˈeɪbl/", "adj. 能够的", "能够的，有能力的", "He was able to read at the age of three.", "他三岁就能阅读了。", "核心词"},
                {"about", "/əˈbaʊt/", "/əˈbaʊt/", "prep. 关于", "关于，大约", "What is the book about?", "这本书是关于什么的？", "核心词"},
                {"above", "/əˈbʌv/", "/əˈbʌv/", "prep. 在...上面", "在...上面，超过", "The birds flew above the clouds.", "鸟儿飞过云层。", "核心词"},
                {"abroad", "/əˈbrɔːd/", "/əˈbrɔːd/", "adv. 在国外", "在国外，到国外", "She went abroad to study medicine.", "她出国学习医学。", "核心词"},
                {"absence", "/ˈæbsəns/", "/ˈæbsəns/", "n. 缺席", "缺席，缺乏", "His absence was noticed by the teacher.", "老师注意到了他的缺席。", "核心词"},
                {"absolute", "/ˈæbsəluːt/", "/ˈæbsəluːt/", "adj. 绝对的", "绝对的，完全的", "It is an absolute necessity.", "这是绝对必要的。", "核心词"},
                {"absorb", "/əbˈzɔːb/", "/əbˈzɔːrb/", "v. 吸收", "吸收，理解", "Plants absorb water from the soil.", "植物从土壤中吸收水分。", "核心词"},
                {"abstract", "/ˈæbstrækt/", "/ˈæbstrækt/", "adj. 抽象的", "抽象的，摘要", "The concept of beauty is abstract.", "美的概念是抽象的。", "核心词"},
                {"academic", "/ˌækəˈdemɪk/", "/ˌækəˈdemɪk/", "adj. 学术的", "学术的，学院的", "She has an impressive academic record.", "她有出色的学业成绩。", "核心词"},
                {"accept", "/əkˈsept/", "/əkˈsept/", "v. 接受", "接受，承认", "Please accept my sincere apologies.", "请接受我真诚的道歉。", "核心词"},
                {"access", "/ˈækses/", "/ˈækses/", "n. 入口", "入口，访问", "Students have access to the library.", "学生可以进入图书馆。", "核心词"},
                {"accident", "/ˈæksɪdənt/", "/ˈæksɪdənt/", "n. 事故", "事故，意外", "There was a car accident on the highway.", "高速公路上发生了车祸。", "核心词"},
                {"accommodation", "/əˌkɒməˈdeɪʃn/", "/əˌkɑːməˈdeɪʃn/", "n. 住宿", "住宿，膳宿", "The university provides accommodation.", "大学提供住宿。", "核心词"},
                {"accompany", "/əˈkʌmpəni/", "/əˈkʌmpəni/", "v. 陪伴", "陪伴，伴随", "She accompanied her friend to the doctor.", "她陪朋友去看医生。", "核心词"},
                {"accomplish", "/əˈkʌmplɪʃ/", "/əˈkʌmplɪʃ/", "v. 完成", "完成，实现", "We accomplished our mission successfully.", "我们成功完成了任务。", "核心词"},
                {"according", "/əˈkɔːdɪŋ/", "/əˈkɔːrdɪŋ/", "prep. 根据", "根据，按照", "According to the weather forecast, it will rain.", "根据天气预报，明天会下雨。", "核心词"},
                {"account", "/əˈkaʊnt/", "/əˈkaʊnt/", "n. 账户", "账户，叙述", "She opened a bank account.", "她开了个银行账户。", "核心词"},
                {"accurate", "/ˈækjərət/", "/ˈækjərət/", "adj. 准确的", "准确的，精确的", "The clock shows the accurate time.", "这个钟显示准确时间。", "核心词"},
                {"achieve", "/əˈtʃiːv/", "/əˈtʃiːv/", "v. 达到", "达到，获得", "He achieved good results in the exam.", "他考试取得了好成绩。", "核心词"},
                {"acknowledge", "/əkˈnɒlɪdʒ/", "/əkˈnɑːlɪdʒ/", "v. 承认", "承认，认可", "She acknowledged her mistake.", "她承认了自己的错误。", "核心词"},
                {"acquire", "/əˈkwaɪə(r)/", "/əˈkwaɪər/", "v. 获得", "获得，取得", "He acquired a good knowledge of English.", "他精通了英语。", "核心词"},
                {"across", "/əˈkrɒs/", "/əˈkrɔːs/", "prep. 穿过", "穿过，横过", "Walk across the bridge.", "走过这座桥。", "核心词"},
                {"active", "/ˈæktɪv/", "/ˈæktɪv/", "adj. 积极的", "积极的，活跃的", "She leads an active lifestyle.", "她过着积极的生活。", "核心词"},
                {"activity", "/ækˈtɪvəti/", "/ækˈtɪvəti/", "n. 活动", "活动，行动", "The children enjoyed outdoor activities.", "孩子们喜欢户外活动。", "核心词"},
                {"actual", "/ˈæktʃuəl/", "/ˈæktʃuəl/", "adj. 实际的", "实际的，真实的", "What were his actual words?", "他的原话是什么？", "核心词"},
                {"adapt", "/əˈdæpt/", "/əˈdæpt/", "v. 适应", "适应，改编", "It took him a while to adapt to his new school.", "他花了一段时间适应新学校。", "核心词"},
                {"add", "/æd/", "/æd/", "v. 添加", "添加，增加", "Add some sugar to the mixture.", "在混合物里加些糖。", "核心词"},
                {"address", "/əˈdres/", "/əˈdres/", "n. 地址", "地址，演说", "Please write your address clearly.", "请写清楚你的地址。", "核心词"},
                {"adequate", "/ˈædɪkwət/", "/ˈædɪkwət/", "adj. 足够的", "足够的，适当的", "The food was adequate but not excellent.", "食物够吃但不算太好。", "核心词"},
                {"adjust", "/əˈdʒʌst/", "/əˈdʒʌst/", "v. 调整", "调整，适应", "You can adjust the seat height.", "你可以调节座位高度。", "核心词"},
                {"administration", "/ədˌmɪnɪˈstreɪʃn/", "/ədˌmɪnɪˈstreɪʃn/", "n. 管理", "管理，行政", "She works in hospital administration.", "她在医院管理部门工作。", "核心词"},
                {"admire", "/ədˈmaɪə(r)/", "/ədˈmaɪər/", "v. 钦佩", "钦佩，欣赏", "I admire your courage.", "我钦佩你的勇气。", "核心词"},
                {"admit", "/ədˈmɪt/", "/ədˈmɪt/", "v. 承认", "承认，允许进入", "He admitted his error.", "他承认了自己的错误。", "核心词"},
                {"adopt", "/əˈdɒpt/", "/əˈdɑːpt/", "v. 采纳", "采纳，收养", "The committee adopted a new policy.", "委员会采纳了新政策。", "核心词"},
                {"adult", "/ˈædʌlt/", "/əˈdʌlt/", "n. 成年人", "成年人", "This movie is for adults only.", "这部电影仅供成年人观看。", "核心词"},
                {"advance", "/ədˈvɑːns/", "/ədˈvæns/", "v. 前进", "前进，提升", "Technology has advanced rapidly.", "技术发展迅速。", "核心词"},
                {"advantage", "/ədˈvɑːntɪdʒ/", "/ədˈvæntɪdʒ/", "n. 优势", "优势，好处", "There are many advantages to living in the city.", "住在城市有很多好处。", "核心词"},
                {"adventure", "/ədˈventʃə(r)/", "/ədˈventʃər/", "n. 冒险", "冒险，冒险经历", "Their journey was a great adventure.", "他们的旅行是一次伟大的冒险。", "核心词"},
                {"advertise", "/ˈædvətaɪz/", "/ˈædvərtaɪz/", "v. 做广告", "做广告，宣传", "They advertised their products on TV.", "他们在电视上做广告宣传产品。", "核心词"},
                {"advice", "/ədˈvaɪs/", "/ədˈvaɪs/", "n. 建议", "建议，劝告", "Can you give me some advice?", "你能给我一些建议吗？", "核心词"},
                {"advise", "/ədˈvaɪz/", "/ədˈvaɪz/", "v. 建议", "建议，劝告", "I would advise you to wait.", "我建议你等一等。", "核心词"},
                {"affair", "/əˈfeə(r)/", "/əˈfer/", "n. 事件", "事件，风流韵事", "The wedding was a grand affair.", "婚礼是一场盛大的活动。", "核心词"},
                {"affect", "/əˈfekt/", "/əˈfekt/", "v. 影响", "影响", "The weather will affect our plans.", "天气会影响我们的计划。", "核心词"},
                {"afford", "/əˈfɔːd/", "/əˈfɔːrd/", "v. 负担得起", "负担得起，提供", "I can't afford a new car.", "我买不起新车。", "核心词"},
                {"afraid", "/əˈfreɪd/", "/əˈfreɪd/", "adj. 害怕的", "害怕的，担心的", "She is afraid of heights.", "她恐高。", "核心词"},
                {"after", "/ˈɑːftə(r)/", "/ˈæftər/", "prep. 在...之后", "在...之后", "We went home after the movie.", "看完电影后我们回家了。", "核心词"},
                {"afternoon", "/ˌɑːftəˈnuːn/", "/ˌæftərˈnuːn/", "n. 下午", "下午", "I'll see you this afternoon.", "今天下午见。", "核心词"},
                {"again", "/əˈɡen/", "/əˈɡen/", "adv. 再一次", "又，再", "Please try again.", "请再试一次。", "核心词"},
                {"against", "/əˈɡenst/", "/əˈɡenst/", "prep. 反对", "反对，靠着", "He leaned against the wall.", "他靠在墙上。", "核心词"},
                {"age", "/eɪdʒ/", "/eɪdʒ/", "n. 年龄", "年龄，时代", "What is your age?", "你多大了？", "核心词"},
                {"agency", "/ˈeɪdʒənsi/", "/ˈeɪdʒənsi/", "n. 代理", "代理，机构", "She works for a travel agency.", "她在旅行社工作。", "核心词"},
                {"agent", "/ˈeɪdʒənt/", "/ˈeɪdʒənt/", "n. 代理人", "代理人，特工", "He is an insurance agent.", "他是保险代理人。", "核心词"},
                {"agree", "/əˈɡriː/", "/əˈɡriː/", "v. 同意", "同意，赞成", "I agree with your opinion.", "我同意你的观点。", "核心词"},
                {"agreement", "/əˈɡriːmənt/", "/əˈɡriːmənt/", "n. 协议", "协议，同意", "We reached an agreement on the price.", "我们就价格达成了协议。", "核心词"},
                {"ahead", "/əˈhed/", "/əˈhed/", "adv. 在前面", "在前面，领先", "Go straight ahead.", "一直往前走。", "核心词"},
                {"aid", "/eɪd/", "/eɪd/", "v. 帮助", "帮助，援助", "First aid is important in emergencies.", "急救在紧急情况下很重要。", "核心词"},
                {"aim", "/eɪm/", "/eɪm/", "v. 瞄准", "目标，瞄准", "He aimed at the target.", "他瞄准了靶子。", "核心词"},
                {"air", "/eə(r)/", "/er/", "n. 空气", "空气，空中", "The air is fresh here.", "这里的空气很清新。", "核心词"},
                {"aircraft", "/ˈeəkrɑːft/", "/ˈerkræft/", "n. 飞机", "飞机，航空器", "The aircraft landed safely.", "飞机安全降落。", "核心词"},
                {"airline", "/ˈeəlaɪn/", "/ˈerlaɪn/", "n. 航空公司", "航空公司", "Which airline are you flying with?", "你坐哪家航空公司？", "核心词"},
                {"airport", "/ˈeəpɔːt/", "/ˈerpɔːrt/", "n. 机场", "机场", "We arrived at the airport early.", "我们很早就到了机场。", "核心词"},
                {"alarm", "/əˈlɑːm/", "/əˈlɑːrm/", "n. 警报", "警报，惊惊慌", "The alarm went off at 6 am.", "闹钟6点响了。", "核心词"},
                {"album", "/ˈælbəm/", "/ˈælbəm/", "n. 相册", "相册，唱片集", "This is a photo album.", "这是一本相册。", "核心词"},
                {"alcohol", "/ˈælkəhɒl/", "/ˈælkəhɔːl/", "n. 酒精", "酒精，含酒精饮料", "Alcohol is bad for your health.", "酒精对身体有害。", "核心词"},
                {"alike", "/əˈlaɪk/", "/əˈlaɪk/", "adj. 相似的", "相似的，相同地", "The two sisters look alike.", "两姐妹长得很像。", "核心词"},
                {"alive", "/əˈlaɪv/", "/əˈlaɪv/", "adj. 活着的", "活着的，在世的", "Is she still alive?", "她还活着吗？", "核心词"},
                {"allow", "/əˈlaʊ/", "/əˈlaʊ/", "v. 允许", "允许，准许", "Smoking is not allowed here.", "这里不允许吸烟。", "核心词"},
                {"almost", "/ˈɔːlməʊst/", "/ˈɔːlmoʊst/", "adv. 几乎", "几乎，差不多", "It's almost dinner time.", "差不多是晚饭时间了。", "核心词"},
                {"alone", "/əˈləʊn/", "/əˈloʊn/", "adj. 单独的", "单独的，独自地", "She lives alone.", "她独自生活。", "核心词"},
                {"along", "/əˈlɒŋ/", "/əˈlɔːŋ/", "prep. 沿着", "沿着向前", "Walk along this road.", "沿着这条路走。", "核心词"},
                {"already", "/ɔːlˈredi/", "/ɔːlˈredi/", "adv. 已经", "已经，早已", "I've already finished my homework.", "我已经完成作业了。", "核心词"},
                {"also", "/ˈɔːlsəʊ/", "/ˈɔːlsoʊ/", "adv. 也", "也，同样", "She also speaks French.", "她也会说法语。", "核心词"},
                {"alter", "/ˈɔːltə(r)/", "/ˈɔːltər/", "v. 改变", "改变，修改", "You can alter your plans if needed.", "如需要你可以改变计划。", "核心词"},
                {"alternative", "/ɔːlˈtɜːnətɪv/", "/ɔːlˈtɜːrnətɪv/", "adj. 替代的", "替代选择，可选的", "Is there an alternative route?", "有别的路吗？", "核心词"},
                {"although", "/ɔːlˈðəʊ/", "/ɔːlˈðoʊ/", "conj. 虽然", "虽然，尽管", "Although it was raining, we went out.", "虽然下雨，我们还是出去了。", "核心词"},
                {"always", "/ˈɔːlweɪz/", "/ˈɔːlweɪz/", "adv. 总是", "总是，永远", "She is always happy.", "她总是很快乐。", "核心词"},
                {"amaze", "/əˈmeɪz/", "/əˈmeɪz/", "v. 使惊奇", "使惊奇，使惊讶", "Her talent amazed everyone.", "她的才华让所有人惊讶。", "核心词"},
                {"ambition", "/æmˈbɪʃn/", "/æmˈbɪʃn/", "n. 雄心", "雄心，志向", "His ambition is to become a doctor.", "他的志向是成为医生。", "核心词"},
                {"ambulance", "/ˈæmbjələns/", "/ˈæmbjələns/", "n. 救护车", "救护车", "Call an ambulance!", "快叫救护车！", "核心词"},
                {"among", "/əˈmʌŋ/", "/əˈmʌŋ/", "prep. 在...之中", "在...之中", "She was among friends.", "她在朋友中间。", "核心词"},
                {"amount", "/əˈmaʊnt/", "/əˈmaʊnt/", "n. 数量", "数量，金额", "A large amount of money was stolen.", "一大笔钱被盗了。", "核心词"},
                {"amuse", "/əˈmjuːz/", "/əˈmjuːz/", "v. 使愉快", "使愉快，逗笑", "The clown amused the children.", "小丑逗孩子们开心。", "核心词"},
                {"analyze", "/ˈænəlaɪz/", "/ˈænəlaɪz/", "v. 分析", "分析，解析", "We need to analyze the data carefully.", "我们需要仔细分析数据。", "核心词"},
                {"ancient", "/ˈeɪnʃənt/", "/ˈeɪnʃənt/", "adj. 古代的", "古代的，古老的", "This is an ancient building.", "这是一座古建筑。", "核心词"},
                {"anger", "/ˈæŋɡə(r)/", "/ˈæŋɡər/", "n. 愤怒", "愤怒，怒火", "He couldn't hide his anger.", "他无法掩饰愤怒。", "核心词"},
                {"angle", "/ˈæŋɡl/", "/ˈæŋɡl/", "n. 角度", "角度，观点", "View it from a different angle.", "从不同角度看。", "核心词"},
                {"angry", "/ˈæŋɡri/", "/ˈæŋɡri/", "adj. 生气的", "生气的，愤怒的", "She was angry with him.", "她生他的气。", "核心词"},
                {"animal", "/ˈænɪml/", "/ˈænɪml/", "n. 动物", "动物", "Dogs are domestic animals.", "狗是家养动物。", "核心词"},
                {"announce", "/əˈnaʊns/", "/əˈnaʊns/", "v. 宣布", "宣布，通知", "They announced their engagement.", "他们宣布订婚了。", "核心词"},
                {"annoy", "/əˈnɔɪ/", "/əˈnɔɪ/", "v. 使烦恼", "使烦恼，打扰", "His noise annoys me.", "他的噪音打扰我。", "核心词"},
                {"annual", "/ˈænjuəl/", "/ˈænjuəl/", "adj. 年度的", "年度的，每年的", "This is our annual meeting.", "这是我们的年度会议。", "核心词"},
                {"another", "/əˈnʌðə(r)/", "/əˈnʌðər/", "adj. 另一个", "另一个，再", "Would you like another cup of tea?", "你想再喝杯茶吗？", "核心词"},
                {"answer", "/ˈɑːnsə(r)/", "/ˈænsər/", "v. 回答", "回答，答复", "Please answer my question.", "请回答我的问题。", "核心词"},
                {"anticipate", "/ænˈtɪsɪpeɪt/", "/ænˈtɪsɪpeɪt/", "v. 预期", "预期，期望", "We anticipate problems with the project.", "我们预期项目会有问题。", "核心词"},
                {"anxiety", "/æŋˈzaɪəti/", "/æŋˈzaɪəti/", "n. 焦虑", "焦虑，担忧", "She felt anxiety about the exam.", "她对考试感到焦虑。", "核心词"},
                {"anxious", "/ˈæŋkʃəs/", "/ˈæŋkʃəs/", "adj. 焦虑的", "焦虑的，担心的", "I am anxious about my results.", "我担心我的成绩。", "核心词"},
                {"any", "/ˈeni/", "/ˈeni/", "adj. 任何", "任何，一些", "Do you have any questions?", "你有问题吗？", "核心词"},
                {"anybody", "/ˈenibɒdi/", "/ˈenibɑːdi/", "pron. 任何人", "任何人", "Is anybody home?", "有人在家吗？", "核心词"},
                {"anyone", "/ˈeniwʌn/", "/ˈeniwʌn/", "pron. 任何人", "任何人", "Can anyone help me?", "有人能帮我吗？", "核心词"},
                {"anything", "/ˈeniθɪŋ/", "/ˈeniθɪŋ/", "pron. 任何事", "任何事", "You can buy anything you like.", "你可以买任何你喜欢的东西。", "核心词"},
                {"anyway", "/ˈeniweɪ/", "/ˈeniweɪ/", "adv. 无论如何", "无论如何，不管怎样", "I'll go anyway.", "无论如何我都要去。", "核心词"},
                {"anywhere", "/ˈeniweə(r)/", "/ˈeniwer/", "adv. 在任何地方", "任何地方", "You can sit anywhere you like.", "你可以坐任何你喜欢的地方。", "核心词"},
                {"apart", "/əˈpɑːt/", "/əˈpɑːrt/", "adv. 分开", "分开，相距", "The two houses are far apart.", "两座房子相距很远。", "核心词"},
                {"apartment", "/əˈpɑːtmənt/", "/əˈpɑːrtmənt/", "n. 公寓", "公寓，一套房间", "She lives in a small apartment.", "她住在一个小公寓里。", "核心词"},
                {"apologize", "/əˈpɒlədʒaɪz/", "/əˈpɑːlədʒaɪz/", "v. 道歉", "道歉，认错", "I apologize for being late.", "我为迟到道歉。", "核心词"},
                {"apparent", "/əˈpærənt/", "/əˈpærənt/", "adj. 明显的", "明显的，表面的", "It was apparent that she was upset.", "很明显她很沮丧。", "核心词"},
                {"appeal", "/əˈpiːl/", "/əˈpiːl/", "v. 呼吁", "呼吁，吸引", "The idea appeals to me.", "这个主意吸引了我。", "核心词"},
                {"appear", "/əˈpɪə(r)/", "/əˈpɪr/", "v. 出现", "出现，看来", "A ghost appeared in the dream.", "梦里出现了幽灵。", "核心词"},
                {"appearance", "/əˈpɪərəns/", "/əˈpɪrəns/", "n. 外观", "外观，外表", "Don't judge by appearance.", "不要以貌取人。", "核心词"},
                {"appetite", "/ˈæpɪtaɪt/", "/ˈæpɪtaɪt/", "n. 食欲", "食欲，胃口", "The walk gave me an appetite.", "散步让我有了食欲。", "核心词"},
                {"apple", "/ˈæpl/", "/ˈæpl/", "n. 苹果", "苹果", "An apple a day keeps the doctor away.", "一天一苹果，医生远离我。", "核心词"},
                {"application", "/ˌæplɪˈkeɪʃn/", "/ˌæplɪˈkeɪʃn/", "n. 申请", "申请，应用", "I sent in my job application.", "我递交了工作申请。", "核心词"},
                {"apply", "/əˈplaɪ/", "/əˈplaɪ/", "v. 申请", "申请，应用", "I'll apply for that job.", "我要申请那份工作。", "核心词"},
                {"appoint", "/əˈpɔɪnt/", "/əˈpɔɪnt/", "v. 任命", "任命，指定", "They appointed him as manager.", "他们任命他为经理。", "核心词"},
                {"appointment", "/əˈpɔɪntmənt/", "/əˈpɔɪntmənt/", "n. 约会", "约会，预约", "I have a doctor appointment.", "我有医生预约。", "核心词"},
                {"appreciate", "/əˈpriːʃieɪt/", "/əˈpriːʃieɪt/", "v. 感激", "感激，欣赏", "I appreciate your help.", "感谢你的帮助。", "核心词"},
                {"approach", "/əˈprəʊtʃ/", "/əˈproʊtʃ/", "v. 接近", "接近，方法", "Winter is approaching.", "冬天即将来临。", "核心词"},
                {"appropriate", "/əˈprəʊpriət/", "/əˈproʊpriət/", "adj. 适当的", "适当的，恰当的", "Wear appropriate clothing.", "穿适当的衣服。", "核心词"},
                {"approve", "/əˈpruːv/", "/əˈpruːv/", "v. 批准", "批准，赞成", "The committee approved the plan.", "委员会批准了这个计划。", "核心词"},
                {"approximate", "/əˈprɒksɪmət/", "/əˈprɑːksɪmət/", "adj. 大约的", "大约的，近似的", "What is the approximate cost?", "大概费用是多少？", "核心词"},
                {"architect", "/ˈɑːkɪtekt/", "/ˈɑːrkɪtekt/", "n. 建筑师", "建筑师，设计师", "The architect designed a modern building.", "建筑师设计了一座现代建筑。", "核心词"},
                {"architecture", "/ˈɑːkɪtektʃə(r)/", "/ˈɑːrkɪtektʃər/", "n. 建筑学", "建筑学，建筑风格", "She studied architecture at university.", "她大学学建筑学。", "核心词"},
                {"area", "/ˈeəriə/", "/ˈeriə/", "n. 区域", "区域，地区", "This is a residential area.", "这是居民区。", "核心词"},
                {"argue", "/ˈɑːɡjuː/", "/ˈɑːrɡjuː/", "v. 争论", "争论，辩论", "They argued about politics.", "他们争论政治问题。", "核心词"},
                {"argument", "/ˈɑːɡjumənt/", "/ˈɑːrɡjumənt/", "n. 争论", "争论，论据", "He won the argument.", "他赢了辩论。", "核心词"},
                {"arise", "/əˈraɪz/", "/əˈraɪz/", "v. 产生", "产生，出现", "Problems arose during the project.", "项目进行中出现了问题。", "核心词"},
                {"arm", "/ɑːm/", "/ɑːrm/", "n. 手臂", "手臂，武器", "She held the baby in her arms.", "她抱着婴儿。", "核心词"},
                {"army", "/ˈɑːmi/", "/ˈɑːrmi/", "n. 军队", "军队，陆军", "He joined the army last year.", "他去年参军了。", "核心词"},
                {"around", "/əˈraʊnd/", "/əˈraʊnd/", "prep. 在周围", "在周围，大约", "We sat around the table.", "我们围坐在桌旁。", "核心词"},
                {"arrange", "/əˈreɪndʒ/", "/əˈreɪndʒ/", "v. 安排", "安排，整理", "I've arranged a meeting for Friday.", "我安排了周五开会。", "核心词"},
                {"arrangement", "/əˈreɪndʒmənt/", "/əˈreɪndʒmənt/", "n. 安排", "安排，布置", "They made arrangements for the wedding.", "他们安排了婚礼。", "核心词"},
                {"arrest", "/əˈrest/", "/əˈrest/", "v. 逮捕", "逮捕，拘留", "The police arrested the suspect.", "警察逮捕了嫌疑人。", "核心词"},
                {"arrival", "/əˈraɪvl/", "/əˈraɪvl/", "n. 到达", "到达，到来", "We waited for his arrival.", "我们等待他的到来。", "核心词"},
                {"arrive", "/əˈraɪv/", "/əˈraɪv/", "v. 到达", "到达，抵达", "What time does the train arrive?", "火车什么时候到？", "核心词"},
                {"arrow", "/ˈærəʊ/", "/ˈæroʊ/", "n. 箭", "箭，箭头", "Follow the arrow to the exit.", "跟着箭头走向出口。", "核心词"},
                {"article", "/ˈɑːtɪkl/", "/ˈɑːrtɪkl/", "n. 文章", "文章，物品", "I read an interesting article.", "我读到一篇有趣的文章。", "核心词"},
                {"artificial", "/ˌɑːtɪˈfɪʃl/", "/ˌɑːrtɪˈfɪʃl/", "adj. 人工的", "人工的，伪造的", "These flowers are artificial.", "这些花是假花。", "核心词"},
                {"artist", "/ˈɑːtɪst/", "/ˈɑːrtɪst/", "n. 艺术家", "艺术家，画家", "She is a talented artist.", "她是一位有才华的艺术家。", "核心词"},
                {"artistic", "/ɑːˈtɪstɪk/", "/ɑːrˈtɪstɪk/", "adj. 艺术的", "艺术的，有艺术感的", "He has an artistic temperament.", "他有艺术家的气质。", "核心词"},
                {"aside", "/əˈsaɪd/", "/əˈsaɪd/", "adv. 在一边", "在一边，到旁边", "He stepped aside to let me pass.", "他走到一边让我过去。", "核心词"},
                {"ask", "/ɑːsk/", "/æsk/", "v. 问", "问，请求", "May I ask you a question?", "我可以问你一个问题吗？", "核心词"},
                {"asleep", "/əˈsliːp/", "/əˈsliːp/", "adj. 睡着的", "睡着的", "The baby is asleep.", "宝宝睡着了。", "核心词"},
                {"aspect", "/ˈæspekt/", "/ˈæspekt/", "n. 方面", "方面，外表", "We discussed every aspect of the plan.", "我们讨论了计划的各个方面。", "核心词"},
                {"assemble", "/əˈsembl/", "/əˈsembl/", "v. 集合", "集合，组装", "They assembled in the hall.", "他们在大厅集合。", "核心词"},
                {"assert", "/əˈsɜːt/", "/əˈsɜːrt/", "v. 断言", "断言，声明", "He asserted his innocence.", "他声称自己是无辜的。", "核心词"},
                {"assess", "/əˈses/", "/əˈses/", "v. 评估", "评估，评定", "We need to assess the situation.", "我们需要评估情况。", "核心词"},
                {"assign", "/əˈsaɪn/", "/əˈsaɪn/", "v. 分配", "分配，指定", "The teacher assigned homework.", "老师布置了作业。", "核心词"},
                {"assist", "/əˈsɪst/", "/əˈsɪst/", "v. 帮助", "帮助，协助", "Can you assist me with this task?", "你能帮我完成这个任务吗？", "核心词"},
                {"assistance", "/əˈsɪstəns/", "/əˈsɪstəns/", "n. 帮助", "帮助，援助", "Thank you for your assistance.", "感谢你的帮助。", "核心词"},
                {"associate", "/əˈsəʊʃieɪt/", "/əˈsoʊʃieɪt/", "v. 关联", "联系，交往", "I associate this song with summer.", "这首歌让我联想到夏天。", "核心词"},
                {"association", "/əˌsəʊsiˈeɪʃn/", "/əˌsoʊsiˈeɪʃn/", "n. 协会", "协会，联想", "She is a member of the association.", "她是协会成员。", "核心词"},
        };


        for (String[] data : vocabData) {
            // 增加一个安全检查，防止数组越界
            if (data.length < 8) {
                System.err.println("⚠️ 跳过格式错误的数据行: " + (data.length > 0 ? data[0] : "空行"));
                continue;
            }

//            try {
//                Word word = new Word();
//                word.setWordText(data[0]);       // 单词
//                word.setMeaning(data[1]);        // 释义
//                word.setVariation(data[2]);      // 变形
//
//                // ✅ 修复重点：确保这里取的是索引 3 (第四列)，且该列确实是 "0" 或 "1"
//                String isCoreStr = data[3].trim();
//                word.setIsCore(Integer.parseInt(isCoreStr));
//
//                word.setCategory("CET-4");
//                word.setFrequency(100);
//
//                words.add(word);
//            } catch (NumberFormatException e) {
//                System.err.println("❌ 数据格式错误，无法将 '" + data[3] + "' 转换为数字。行数据: " + String.join(", ", data));
//                // 可以选择抛出异常停止，或者 continue 跳过这条错误数据
//                throw e;
//            }
//        }
            try {
                Word word = new Word();

                // 1. 设置单词
                word.setWordText(data[0].trim());

                // 2. 设置音标 (假设实体类有 phonetic 字段，没有则忽略)
                // word.setPhonetic(data[1].trim());

                // 3. 设置变形
                word.setVariation(data[2].trim());

                // 4. 设置释义 (取第 4 列 或 第 5 列，看你需要哪个)
                word.setMeaning(data[4].trim()); // 这里取纯释义 "放弃，遗弃"

                // 5. 设置例句 (假设实体类有 sentence 和 sentenceTrans 字段)
                // word.setSentence(data[5].trim());
                // word.setSentenceTrans(data[6].trim());

                // 6. ✅ 关键修复：解析“是否核心”
                // 取最后一列 (索引 7)，判断是否为 "核心词"
                String coreFlag = data[7].trim();
                int isCore = 0;

                if ("核心词".equals(coreFlag) || "1".equals(coreFlag) || "是".equals(coreFlag)) {
                    isCore = 1;
                } else {
                    isCore = 0;
                }
                word.setIsCore(isCore);

                // 设置默认分类
                word.setCategory("CET-4");
                word.setFrequency(isCore == 1 ? 100 : 50);

                words.add(word);

            } catch (Exception e) {
                System.err.println("❌ 处理数据行时出错: " + String.join(" | ", data));
                e.printStackTrace();
                throw e; // 抛出异常停止启动，以便你修复数据
            }
        }

        System.out.println("✅ 成功解析 " + words.size() + " 条词汇数据。");
        return words;
    }
}