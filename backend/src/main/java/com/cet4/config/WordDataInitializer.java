package com.cet4.config; // 确保包名和你实际的一致

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.Word;
import com.cet4.mapper.WordMapper;
import org.junit.jupiter.api.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
@Order(2)
public class WordDataInitializer implements CommandLineRunner {
    
    @Autowired
    private WordMapper wordMapper;
    
    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据
        if (wordMapper.count() > 0) {
            System.out.println("词汇数据已存在，跳过初始化");
            return;
        }
        
        System.out.println("开始导入四级词汇数据...");
        
        // 四级核心词汇（精选100词作为初始数据，可后续扩展）
        List<Word> words = getCoreVocabulary();
        
        for (Word word : words) {
            try {
                wordMapper.insert(word);
            } catch (Exception e) {
                // 忽略重复插入
            }
        }
        
        System.out.println("已导入 " + wordMapper.count() + " 个词汇");
    }
    
    private List<Word> getCoreVocabulary() {
        List<Word> words = new ArrayList<>();
        
        // 精选四级核心词汇（含音标、释义、真题例句）
        String[][] vocabulary = {
            {"abandon", "/əˈbændən/", "/əˈbændən/", "v. 放弃，遗弃", "放弃，遗弃", "He abandoned his wife and children.", "他遗弃了妻子和孩子。"},
            {"ability", "/əˈbɪləti/", "/əˈbɪləti/", "n. 能力", "能力", "She has the ability to speak three languages.", "她有能力说三种语言。"},
            {"able", "/ˈeɪbl/", "/ˈeɪbl/", "adj. 能够的，有能力的", "能够的，有能力的", "He was able to read at the age of three.", "他三岁就能阅读了。"},
            {"about", "/əˈbaʊt/", "/əˈbaʊt/", "prep. 关于", "关于", "What is the book about?", "这本书是关于什么的？"},
            {"above", "/əˈbʌv/", "/əˈbʌv/", "prep. 在...上面", "在...上面", "The bird flew above the clouds.", "鸟飞在云层之上。"},
            {"abroad", "/əˈbrɔːd/", "/əˈbrɔːd/", "adv. 在国外", "在国外", "She went abroad to study medicine.", "她出国学医。"},
            {"absence", "/ˈæbsəns/", "/ˈæbsəns/", "n. 缺席，不在", "缺席，不在", "His absence was noted by the teacher.", "老师注意到了他的缺席。"},
            {"absolute", "/ˈæbsəluːt/", "/ˈæbsəluːt/", "adj. 绝对的，完全的", "绝对的，完全的", "It is an absolute necessity.", "这是绝对必要的。"},
            {"absorb", "/əbˈzɔːb/", "/əbˈzɔːrb/", "v. 吸收，理解", "吸收，理解", "Plants absorb water from the soil.", "植物从土壤中吸收水分。"},
            {"abstract", "/ˈæbstrækt/", "/ˈæbstrækt/", "adj. 抽象的", "抽象的", "The concept of beauty is abstract.", "美的概念是抽象的。"},
            {"academic", "/ˌækəˈdemɪk/", "/ˌækəˈdemɪk/", "adj. 学术的", "学术的", "She has an impressive academic record.", "她有令人印象深刻的学业成绩。"},
            {"accept", "/əkˈsept/", "/əkˈsept/", "v. 接受，承认", "接受，承认", "Please accept my sincere apologies.", "请接受我真诚的道歉。"},
            {"access", "/ˈækses/", "/ˈækses/", "n. 入口，访问 v. 访问", "入口，访问", "Students have access to the library.", "学生可以进入图书馆。"},
            {"accident", "/ˈæksɪdənt/", "/ˈæksɪdənt/", "n. 事故，意外", "事故，意外", "There was a car accident on the highway.", "公路上发生了车祸。"},
            {"accompany", "/əˈkʌmpəni/", "/əˈkʌmpəni/", "v. 陪伴，陪同", "陪伴，陪同", "She accompanied her friend to the doctor.", "她陪朋友去看医生。"},
            {"accomplish", "/əˈkʌmplɪʃ/", "/əˈkʌmplɪʃ/", "v. 完成，实现", "完成，实现", "We accomplished our mission successfully.", "我们成功完成了任务。"},
            {"according", "/əˈkɔːdɪŋ/", "/əˈkɔːrdɪŋ/", "prep. 根据，按照", "根据，按照", "According to the weather forecast, it will rain.", "根据天气预报，会有雨。"},
            {"account", "/əˈkaʊnt/", "/əˈkaʊnt/", "n. 账户，描述", "账户，描述", "He opened a bank account.", "他开了个银行账户。"},
            {"accurate", "/ˈækjərət/", "/ˈækjərət/", "adj. 准确的，精确的", "准确的，精确的", "The clock shows the accurate time.", "时钟显示准确的时间。"},
            {"achieve", "/əˈtʃiːv/", "/əˈtʃiːv/", "v. 实现，达到", "实现，达到", "She achieved excellent results in her exams.", "她在考试中取得了优异成绩。"},
            {"acknowledge", "/əkˈnɒlɪdʒ/", "/əkˈnɑːlɪdʒ/", "v. 承认，认可", "承认，认可", "He acknowledged his mistake.", "他承认了自己的错误。"},
            {"acquire", "/əˈkwaɪər/", "/əˈkwaɪər/", "v. 获得，取得", "获得，取得", "She acquired a good knowledge of English.", "她精通了英语。"},
            {"across", "/əˈkrɒs/", "/əˈkrɔːs/", "prep. 穿过", "穿过", "Walk across the street.", "穿过街道。"},
            {"active", "/ˈæktɪv/", "/ˈæktɪv/", "adj. 积极的，主动的", "积极的，主动的", "She is very active in school activities.", "她积极参与学校活动。"},
            {"activity", "/ækˈtɪvəti/", "/ækˈtɪvəti/", "n. 活动", "活动", "The children enjoyed outdoor activities.", "孩子们喜欢户外活动。"},
            {"actual", "/ˈæktʃuəl/", "/ˈæktʃuəl/", "adj. 实际的，真实的", "实际的，真实的", "What were his actual words?", "他的实际原话是什么？"},
            {"adapt", "/əˈdæpt/", "/əˈdæpt/", "v. 适应，调整", "适应，调整", "It took him a while to adapt to his new school.", "他花了一段时间适应新学校。"},
            {"add", "/æd/", "/æd/", "v. 添加，增加", "添加，增加", "Add some sugar to the mixture.", "在混合物中加些糖。"},
            {"address", "/əˈdres/", "/əˈdres/", "n. 地址 v. 解决", "地址，解决", "Please write your address clearly.", "请写清楚你的地址。"},
            {"adequate", "/ˈædɪkwət/", "/ˈædɪkwət/", "adj. 足够的，适当的", "足够的，适当的", "Make sure you get adequate sleep.", "确保你有足够的睡眠。"},
            {"adjust", "/əˈdʒʌst/", "/əˈdʒʌst/", "v. 调整，适应", "调整，适应", "You can adjust the seat height.", "你可以调节座椅高度。"},
            {"administration", "/ədˌmɪnɪˈstreɪʃn/", "/ədˌmɪnɪˈstreɪʃn/", "n. 管理，行政", "管理，行政", "She works in hospital administration.", "她在医院管理部门工作。"},
            {"admire", "/ədˈmaɪər/", "/ədˈmaɪər/", "v. 钦佩，欣赏", "钦佩，欣赏", "I admire your courage.", "我钦佩你的勇气。"},
            {"admit", "/ədˈmɪt/", "/ədˈmɪt/", "v. 承认，允许进入", "承认，允许进入", "He admitted his guilt.", "他承认了罪行。"},
            {"adopt", "/əˈdɒpt/", "/əˈdɑːpt/", "v. 采取，收养", "采取，收养", "They adopted a child from China.", "他们从中国收养了一个孩子。"},
            {"adult", "/ˈædʌlt/", "/əˈdʌlt/", "n. 成年人", "成年人", "This movie is for adults only.", "这部电影只适合成年人。"},
            {"advance", "/ədˈvɑːns/", "/ədˈvæns/", "v. 前进，推进", "前进，推进", "The army advanced towards the city.", "军队向城市推进。"},
            {"advantage", "/ədˈvɑːntɪdʒ/", "/ədˈvæntɪdʒ/", "n. 优势，好处", "优势，好处", "There are many advantages to living in the city.", "生活在城市有很多优势。"},
            {"adventure", "/ədˈventʃər/", "/ədˈventʃər/", "n. 冒险，奇遇", "冒险，奇遇", "Their journey was a great adventure.", "他们的旅程是一次伟大的冒险。"},
            {"advertise", "/ˈædvərtaɪz/", "/ˈædvərtaɪz/", "v. 做广告，宣传", "做广告，宣传", "They advertised their products on TV.", "他们在电视上做产品广告。"},
            {"advice", "/ədˈvaɪs/", "/ədˈvaɪs/", "n. 建议，劝告", "建议，劝告", "Can you give me some advice?", "你能给我一些建议吗？"},
            {"advise", "/ədˈvaɪz/", "/ədˈvaɪz/", "v. 建议，劝告", "建议，劝告", "I would advise you to wait.", "我建议你等一等。"},
            {"affair", "/əˈfeər/", "/əˈfer/", "n. 事件，业务", "事件，业务", "The wedding was a grand affair.", "婚礼是一场盛大的活动。"},
            {"affect", "/əˈfekt/", "/əˈfekt/", "v. 影响", "影响", "The weather will affect our plans.", "天气会影响我们的计划。"},
            {"afford", "/əˈfɔːd/", "/əˈfɔːrd/", "v. 负担得起", "负担得起", "I can't afford a new car.", "我买不起新车。"},
            {"afraid", "/əˈfreɪd/", "/əˈfreɪd/", "adj. 害怕的", "害怕的", "She is afraid of spiders.", "她害怕蜘蛛。"},
            {"after", "/ˈɑːftər/", "/ˈæftər/", "prep. 在...之后", "在...之后", "We'll go after lunch.", "我们午饭后去。"},
            {"afternoon", "/ˌɑːftəˈnuːn/", "/ˌæftərˈnuːn/", "n. 下午", "下午", "See you this afternoon.", "下午见。"},
            {"again", "/əˈɡen/", "/əˈɡen/", "adv. 再一次", "再一次", "Please try again.", "请再试一次。"},
            {"against", "/əˈɡenst/", "/əˈɡenst/", "prep. 反对，靠着", "反对，靠着", "He leaned against the wall.", "他靠在墙上。"},
            {"age", "/eɪdʒ/", "/eɪdʒ/", "n. 年龄，时代", "年龄，时代", "What is your age?", "你多大了？"},
            {"agency", "/ˈeɪdʒənsi/", "/ˈeɪdʒənsi/", "n. 代理，机构", "代理，机构", "She works for a travel agency.", "她在旅行社工作。"},
            {"agent", "/ˈeɪdʒənt/", "/ˈeɪdʒənt/", "n. 代理人，代理商", "代理人，代理商", "He is an insurance agent.", "他是保险代理人。"},
            {"agree", "/əˈɡriː/", "/əˈɡriː/", "v. 同意，赞成", "同意，赞成", "I agree with your opinion.", "我同意你的观点。"},
            {"agreement", "/əˈɡriːmənt/", "/əˈɡriːmənt/", "n. 协议，同意", "协议，同意", "We reached an agreement on the price.", "我们就价格达成了协议。"},
            {"ahead", "/əˈhed/", "/əˈhed/", "adv. 在前面", "在前面", "Go straight ahead.", "一直往前走。"},
            {"aid", "/eɪd/", "/eɪd/", "n. 帮助，援助", "帮助，援助", "First aid is important in emergencies.", "急救在紧急情况下很重要。"},
            {"aim", "/eɪm/", "/eɪm/", "v. 瞄准 n. 目标", "瞄准，目标", "His aim is to become a doctor.", "他的目标是成为一名医生。"},
            {"air", "/eər/", "/er/", "n. 空气，空中", "空气，空中", "The air is fresh today.", "今天空气很新鲜。"},
            {"aircraft", "/ˈeəkrɑːft/", "/ˈerkræft/", "n. 飞机", "飞机", "The aircraft landed safely.", "飞机安全着陆。"},
            {"airline", "/ˈeərlaɪn/", "/ˈerlaɪn/", "n. 航空公司", "航空公司", "Which airline are you flying with?", "你坐哪家航空公司？"},
            {"airport", "/ˈeərpɔːt/", "/ˈerpɔːrt/", "n. 机场", "机场", "We arrived at the airport early.", "我们很早就到了机场。"},
            {"alarm", "/əˈlɑːm/", "/əˈlɑːrm/", "n. 警报，惊慌", "警报，惊慌", "The alarm went off at 6 am.", "闹钟在早上6点响了。"},
            {"album", "/ˈælbəm/", "/ˈælbəm/", "n. 相册，专辑", "相册，专辑", "This is a photo album.", "这是一本相册。"},
            {"alcohol", "/ˈælkəhɒl/", "/ˈælkəhɔːl/", "n. 酒精，含酒精的饮料", "酒精，含酒精的饮料", "Alcohol is bad for your health.", "酒精对身体有害。"},
            {"alike", "/əˈlaɪk/", "/əˈlaɪk/", "adj. 相同的，相似的", "相同的，相似的", "The two sisters look alike.", "两姐妹长得很像。"},
            {"alive", "/əˈlaɪv/", "/əˈlaɪv/", "adj. 活着的", "活着的", "Is she still alive?", "她还活着吗？"},
            {"allow", "/əˈlaʊ/", "/əˈlaʊ/", "v. 允许", "允许", "Smoking is not allowed here.", "这里不允许吸烟。"},
            {"almost", "/ˈɔːlməʊst/", "/ˈɔːlmoʊst/", "adv. 几乎，差不多", "几乎，差不多", "It's almost time to go.", "差不多是时候走了。"},
            {"alone", "/əˈləʊn/", "/əˈloʊn/", "adj. 单独的", "单独的", "She lives alone.", "她独自生活。"},
            {"along", "/əˈlɒŋ/", "/əˈlɔːŋ/", "prep. 沿着", "沿着", "Walk along this road.", "沿着这条路走。"},
            {"already", "/ɔːlˈredi/", "/ɔːlˈredi/", "adv. 已经", "已经", "I've already finished my homework.", "我已经完成了作业。"},
            {"also", "/ˈɔːlsəʊ/", "/ˈɔːlsoʊ/", "adv. 也", "也", "She also likes reading.", "她也喜欢阅读。"},
            {"alter", "/ˈɔːltər/", "/ˈɔːltər/", "v. 改变，修改", "改变，修改", "You can alter your plans if needed.", "如需要你可以改变计划。"},
            {"alternative", "/ɔːlˈtɜːnətɪv/", "/ɔːlˈtɜːrnətɪv/", "adj. 替代的 n. 替代品", "替代的，替代品", "Is there an alternative route?", "有别的路线吗？"},
            {"although", "/ɔːlˈðəʊ/", "/ɔːlˈðoʊ/", "conj. 虽然，尽管", "虽然，尽管", "Although it was raining, we went out.", "虽然下雨，我们还是出去了。"},
            {"always", "/ˈɔːlweɪz/", "/ˈɔːlweɪz/", "adv. 总是，永远", "总是，永远", "She is always happy.", "她总是很开心。"},
            {"amaze", "/əˈmeɪz/", "/əˈmeɪz/", "v. 使惊奇", "使惊奇", "Her talent never ceases to amaze me.", "她的才能总是让我惊奇。"},
            {"ambition", "/æmˈbɪʃn/", "/æmˈbɪʃn/", "n. 雄心，野心", "雄心，野心", "His ambition is to become a scientist.", "他的雄心是成为一名科学家。"},
            {"ambulance", "/ˈæmbjələns/", "/ˈæmbjələns/", "n. 救护车", "救护车", "Call an ambulance!", "叫救护车！"},
            {"among", "/əˈmʌŋ/", "/əˈmʌŋ/", "prep. 在...之中", "在...之中", "She was among friends.", "她在朋友之中。"},
            {"amount", "/əˈmaʊnt/", "/əˈmaʊnt/", "n. 数量，总额", "数量，总额", "A large amount of money was stolen.", "一大笔钱被偷了。"},
            {"amuse", "/əˈmjuːz/", "/əˈmjuːz/", "v. 使愉快，逗笑", "使愉快，逗笑", "The clown amused the children.", "小丑逗乐了孩子们。"},
            {"analyze", "/ˈænəlaɪz/", "/ˈænəlaɪz/", "v. 分析", "分析", "We need to analyze the data carefully.", "我们需要仔细分析数据。"},
            {"ancient", "/ˈeɪnʃənt/", "/ˈeɪnʃənt/", "adj. 古代的，古老的", "古代的，古老的", "They visited an ancient temple.", "他们参观了一座古庙。"},
            {"and", "/ænd/", "/ænd/", "conj. 和", "和", "I like tea and coffee.", "我喜欢茶和咖啡。"},
            {"anger", "/ˈæŋɡər/", "/ˈæŋɡər/", "n. 愤怒", "愤怒", "He couldn't hide his anger.", "他无法隐藏他的愤怒。"},
            {"angle", "/ˈæŋɡl/", "/ˈæŋɡl/", "n. 角度", "角度", "Measure the angle with a protractor.", "用量角器测量角度。"},
            {"angry", "/ˈæŋɡri/", "/ˈæŋɡri/", "adj. 生气的", "生气的", "She was angry with him.", "她生他的气。"},
            {"animal", "/ˈænɪml/", "/ˈænɪml/", "n. 动物", "动物", "Dogs are domestic animals.", "狗是家养动物。"},
            {"announce", "/əˈnaʊns/", "/əˈnaʊns/", "v. 宣布，通知", "宣布，通知", "They announced their engagement.", "他们宣布订婚了。"},
            {"annoy", "/əˈnɔɪ/", "/əˈnɔɪ/", "v. 使烦恼，打扰", "使烦恼，打扰", "His constant complaints annoy me.", "他不断的抱怨让我很烦。"},
            {"annual", "/ˈænjuəl/", "/ˈænjuəl/", "adj. 年度的，每年的", "年度的，每年的", "This is our annual meeting.", "这是我们的年度会议。"},
            {"another", "/əˈnʌðər/", "/əˈnʌðər/", "adj. 另一个", "另一个", "Would you like another cup of tea?", "你想要再喝杯茶吗？"},
            {"answer", "/ˈɑːnsər/", "/ˈænsər/", "n. 答案 v. 回答", "答案，回答", "I don't know the answer.", "我不知道答案。"},
            {"anticipate", "/ænˈtɪsɪpeɪt/", "/ænˈtɪsɪpeɪt/", "v. 预期，期望", "预期，期望", "We anticipate problems with the project.", "我们预期这个项目会有问题。"},
            {"anxiety", "/æŋˈzaɪəti/", "/æŋˈzaɪəti/", "n. 焦虑，担心", "焦虑，担心", "She felt great anxiety before the exam.", "考试前她感到非常焦虑。"},
            {"anxious", "/ˈæŋkʃəs/", "/ˈæŋkʃəs/", "adj. 焦虑的，担忧的", "焦虑的，担忧的", "I am anxious about my job interview.", "我担心我的工作面试。"},
            {"any", "/ˈeni/", "/ˈeni/", "adj. 任一的，任何的", "任一的，任何的", "Do you have any questions?", "你有问题吗？"},
            {"anybody", "/ˈenibɒdi/", "/ˈenibɑːdi/", "pron. 任何人", "任何人", "Is anybody home?", "有人在家吗？"},
            {"anyone", "/ˈeniwʌn/", "/ˈeniwʌn/", "pron. 任何人", "任何人", "Can anyone help me?", "有人能帮我吗？"},
            {"anything", "/ˈeniθɪŋ/", "/ˈeniθɪŋ/", "pron. 任何事", "任何事", "You can buy anything you want.", "你可以买任何你想要的东西。"},
            {"anyway", "/ˈeniweɪ/", "/ˈeniweɪ/", "adv. 无论如何", "无论如何", "I don't like it, but I'll go anyway.", "我不喜欢它，但无论如何我会去。"},
            {"anywhere", "/ˈeniweər/", "/ˈeniwer/", "adv. 在任何地方", "在任何地方", "You can sit anywhere you like.", "你想坐哪儿坐哪儿。"}
        };
        
        Random random = new Random();
        for (String[] item : vocabulary) {
            Word word = new Word();
            word.setWord(item[0]);
            word.setPhoneticUk(item[1]);
            word.setPhoneticUs(item[2]);
            word.setDefinition(item[3]);
            word.setTranslation(item[4]);
            word.setExample(item[5]);
            word.setExampleTranslation(item[6]);
            word.setCategory("核心词汇");
            word.setDifficulty(random.nextInt(3) + 1);
            words.add(word);
        }
        
        return words;
    }
}
