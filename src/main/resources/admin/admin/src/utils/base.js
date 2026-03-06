const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot7d538/",
            name: "springboot7d538",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot7d538/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于JavaWeb的图书管理系统的设计与实现 "
        } 
    }
}
export default base
