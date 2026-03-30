package com.example.movieapp.config;

import com.example.movieapp.model.Movie;
import com.example.movieapp.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedMovies(MovieRepository movieRepository) {
        return args -> {
            saveIfMissing(movieRepository, createMovie(
                    "霸王别姬",
                    "Farewell My Concubine",
                    "陈凯歌",
                    "张国荣 / 张丰毅 / 巩俐",
                    "剧情 / 爱情",
                    1993,
                    "中国大陆 / 中国香港",
                    171,
                    "段小楼与程蝶衣跨越半个世纪的命运交错，折射出戏梦人生与时代洪流的拉扯。",
                    "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "盗梦空间",
                    "Inception",
                    "Christopher Nolan",
                    "Leonardo DiCaprio / Joseph Gordon-Levitt / Elliot Page",
                    "科幻 / 悬疑 / 冒险",
                    2010,
                    "美国 / 英国",
                    148,
                    "一支潜入梦境的团队执行最后一次任务，在多层梦境中面对记忆、愧疚与现实的边界。",
                    "https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "海街日记",
                    "Our Little Sister",
                    "是枝裕和",
                    "绫濑遥 / 长泽雅美 / 夏帆 / 广濑铃",
                    "剧情 / 家庭",
                    2015,
                    "日本",
                    127,
                    "镰仓老宅里，三姐妹与同父异母的妹妹相遇，重新学习如何面对失去、陪伴与成长。",
                    "https://images.unsplash.com/photo-1513106580091-1d82408b8cd6?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "布达佩斯大饭店",
                    "The Grand Budapest Hotel",
                    "Wes Anderson",
                    "Ralph Fiennes / Tony Revolori / Saoirse Ronan",
                    "剧情 / 喜剧 / 冒险",
                    2014,
                    "美国 / 德国 / 英国",
                    100,
                    "传奇礼宾员古斯塔夫与大堂新人的冒险横穿欧陆，优雅外壳下裹着荒诞与怀旧。",
                    "https://images.unsplash.com/photo-1502139214982-d0ad755818d8?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "寄生虫",
                    "Parasite",
                    "奉俊昊",
                    "宋康昊 / 李善均 / 赵汝贞",
                    "剧情 / 惊悚",
                    2019,
                    "韩国",
                    132,
                    "两个阶层的家庭因一场精心设计的接近而交错，最终滑向失控的黑色寓言。",
                    "https://images.unsplash.com/photo-1524985069026-dd778a71c7b4?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "花样年华",
                    "In the Mood for Love",
                    "王家卫",
                    "梁朝伟 / 张曼玉",
                    "剧情 / 爱情",
                    2000,
                    "中国香港",
                    98,
                    "在狭窄楼道与潮湿霓虹之间，两位邻居克制而漫长地靠近彼此。",
                    "https://images.unsplash.com/photo-1478720568477-152d9b164e26?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "千与千寻",
                    "Spirited Away",
                    "宫崎骏",
                    "柊瑠美 / 入野自由 / 夏木真理",
                    "动画 / 奇幻 / 冒险",
                    2001,
                    "日本",
                    125,
                    "少女闯入神灵世界，为了拯救父母也为了找回名字与勇气而不断前行。",
                    "https://images.unsplash.com/photo-1512149177596-f817c7ef5d4c?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "燃烧",
                    "Burning",
                    "李沧东",
                    "刘亚仁 / 史蒂文·元 / 全钟瑞",
                    "剧情 / 悬疑",
                    2018,
                    "韩国",
                    148,
                    "欲望、阶层与怀疑在寂静中慢慢积压，变成一团难以确认来源的火。",
                    "https://images.unsplash.com/photo-1518929458119-e5bf444c30f4?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "爱在黎明破晓前",
                    "Before Sunrise",
                    "Richard Linklater",
                    "Ethan Hawke / Julie Delpy",
                    "剧情 / 爱情",
                    1995,
                    "美国 / 奥地利 / 瑞士",
                    101,
                    "一场火车上的偶遇延伸成维也纳的一夜漫游，像把青春最轻的部分留在了清晨前。",
                    "https://images.unsplash.com/photo-1485846234645-a62644f84728?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "一次别离",
                    "A Separation",
                    "Asghar Farhadi",
                    "佩曼·莫阿迪 / 蕾拉·哈塔米 / 沙哈布·侯赛尼",
                    "剧情 / 家庭",
                    2011,
                    "伊朗 / 法国",
                    123,
                    "一场离婚与一场意外，让每个人都站在道德与现实的狭窄缝隙里。",
                    "https://images.unsplash.com/photo-1440404653325-ab127d49abc1?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "楚门的世界",
                    "The Truman Show",
                    "Peter Weir",
                    "Jim Carrey / Laura Linney / Ed Harris",
                    "剧情 / 科幻",
                    1998,
                    "美国",
                    103,
                    "当一个人发现自己的生活只是被观看的节目，他才真正开始追问自由是什么。",
                    "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "银翼杀手2049",
                    "Blade Runner 2049",
                    "Denis Villeneuve",
                    "Ryan Gosling / Harrison Ford / Ana de Armas",
                    "科幻 / 剧情 / 悬疑",
                    2017,
                    "美国 / 加拿大 / 英国",
                    164,
                    "在湿冷的未来城市里，复制人与记忆、人性与孤独一起发出缓慢而持久的回声。",
                    "https://images.unsplash.com/photo-1504384308090-c894fdcc538d?auto=format&fit=crop&w=900&q=80"
            ));
            saveIfMissing(movieRepository, createMovie(
                    "小偷家族",
                    "Shoplifters",
                    "是枝裕和",
                    "中川雅也 / 安藤樱 / 松冈茉优",
                    "剧情 / 家庭",
                    2018,
                    "日本",
                    121,
                    "几个被生活边缘化的人拼出一个临时家庭，也让亲情与法律彼此碰撞。",
                    "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=900&q=80"
            ));
        };
    }

    private void saveIfMissing(MovieRepository movieRepository, Movie movie) {
        if (!movieRepository.existsByTitle(movie.getTitle())) {
            movieRepository.save(movie);
        }
    }

    private Movie createMovie(
            String title,
            String originalTitle,
            String director,
            String castMembers,
            String genre,
            int releaseYear,
            String region,
            int durationMinutes,
            String synopsis,
            String posterUrl
    ) {
        Movie movie = new Movie();
        movie.setTitle(title);
        movie.setOriginalTitle(originalTitle);
        movie.setDirector(director);
        movie.setCastMembers(castMembers);
        movie.setGenre(genre);
        movie.setReleaseYear(releaseYear);
        movie.setRegion(region);
        movie.setDurationMinutes(durationMinutes);
        movie.setSynopsis(synopsis);
        movie.setPosterUrl(posterUrl);
        return movie;
    }
}
