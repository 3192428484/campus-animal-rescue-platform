const base = {
    get() {
        return {
            url : "http://localhost:8080/springbooth8zy2j87/",
            name: "springbooth8zy2j87",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbooth8zy2j87/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于SpringBoot的校园流浪动物救助平台"
        } 
    }
}
export default base
