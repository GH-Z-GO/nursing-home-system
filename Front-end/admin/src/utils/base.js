const base = {
    get() {
        return {
            url : "http://localhost:8080/yanglaoyuanguanli/",
            name: "yanglaoyuanguanli",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/yanglaoyuanguanli/front/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "颐年雅居"
        } 
    }
}
export default base
// 定义了一个名为base的对象，其中包含了两个方法：get和getProjectName。get方法返回一个包含url、
// name和indexUrl属性的对象，分别表示项目的基本URL、名称和退出到首页的链接。
// getProjectName方法返回一个包含projectName属性的对象，表示项目的名称。