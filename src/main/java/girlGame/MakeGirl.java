package girlGame;
import java.util.ArrayList;
import java.util.Arrays;

public class MakeGirl {
	public static Girl makeGirl(int vis, int per, String name) {
		Girl girl = null;
		if(vis == 0) {
			if(per == 0) {
				girl = makeHaru(name);
			}else if(per == 1){
				girl = makeNagisa(name);
			}
		}else if(vis == 1) {
			if(per == 0) {
				girl = makeTomoda(name);
			}else if(per == 1) {
				girl = makeKotori(name);
			}
		}
		return girl;
	}
	
	public static Girl makeHaru(String name) {
	    ArrayList<String> talk = new ArrayList<>(Arrays.asList("君が" + name + "君？よかったら私とデートしない？","デート楽しかったね～。<br>えっ、プレゼント？私にくれるの？","ありがとう…。嬉しい。私player君のことすきかも///",
	    		"そっか～じゃあトモダ君を誘うわ、またね～<br>bad end","そうだよね！勘違いしちゃった、恥ずかし～///<br>true end","本当！？これからよろしくね、player君♡<br>happy end"));
	    ArrayList<String> image = new ArrayList<>(Arrays.asList("img/haru/haru.normal.png", "img/haru/haru.bad.png","img/haru/haru.true.png", "img/haru/haru.happy.png"));
	    ArrayList<String> response1 = new ArrayList<>(Arrays.asList("デートしよう","これ友田の","俺たち付き合おう"));
	    ArrayList<String> response2 = new ArrayList<>(Arrays.asList("忙しい","うん！あげる","俺は普通"));
	   
	    return new Girl("はる", talk, image, response1, response2);
	}

	public static Girl makeNagisa(String name) {
	    ArrayList<String> talk = new ArrayList<>(Arrays.asList("ふ～ん、君が"+ name +"君？ヒマならデート行こうよ！","歩き疲れた～、ん？<br>プレゼントくれるの？気が利くじゃん！","ありがと！アタシplayer君に興味あるんだけど、付き合わない？",
	    		"なによ、豆腐の角に頭ぶつけて〇ね！<br>bad end","ちぇ～期待して損した<br>true end","えへへ♡よろしくねっ<br>happy end"));
	    ArrayList<String> image = new ArrayList<>(Arrays.asList("img/nagisa/nagisa.normal.png","img/nagisa/nagisa.bad.png", "img/nagisa/nagisa.true.png", "img/nagisa/nagisa.happy.png"));
	    ArrayList<String> response1 = new ArrayList<>(Arrays.asList("是非しましょう！","君のじゃないんだ","付き合おう"));
	    ArrayList<String> response2 = new ArrayList<>(Arrays.asList("お前とはなぁ","どうぞ","興味ないね"));
	    return new Girl("なぎさ", talk, image, response1, response2);
	}

	public static Girl makeTomoda(String name) {
	    ArrayList<String> talk = new ArrayList<>(Arrays.asList("えっもしかして俺のこと言ってる？<br>じゃあ俺とデートしようか♡","ふ～、楽しかったな。ん？なにか俺にくれるの？","ありがとう。嬉しいよ！これからも仲良くしてくれなっ！",
	    		"なんだよ…！俺は好きだったのに！！<br>bad end","そっか！残念！<br>true end","えっ！？俺と付き合いたいの？よっ、よろしく～///<br>happy end"));
	    ArrayList<String> image = new ArrayList<>(Arrays.asList("img/tomoda/tomoda.normal.png", "img/tomoda/tomoda.bad.png","img/tomoda/tomoda.true.png", "img/tomoda/tomoda.happy.png"));
	    ArrayList<String> response1 = new ArrayList<>(Arrays.asList("へいへい","やらん","俺お前好き"));
	    ArrayList<String> response2 = new ArrayList<>(Arrays.asList("俺女派なんだ","うん","俺お前嫌い"));
	    return new Girl("ともだ", talk, image, response1, response2);
	}

	
	public static Girl makeKotori(String name) {
		ArrayList<String> talk = new ArrayList<>(Arrays.asList("はじめまして♡"+ name +"君っていうんだね！デートいかない？","ありがとっ！楽しかったよ♡え？なにかくれるの？","指輪ありがとう♡私たち結婚しようね","(…聞こえなかったのかな？)<br>bad end","ふ～ん(なんやねん)<br>true end","なによ軽々しくOKしてきやがって！監禁してやる！<br>happy end"));
		ArrayList<String> image = new ArrayList<>(Arrays.asList("img/kotori/kotori.normal.png","img/kotori/kotori.bad.png","img/kotori/kotori.true.png","img/kotori/kotori.happy.png"));
		ArrayList<String> response1 = new ArrayList<>(Arrays.asList("いいよ♡","やらん","俺と結婚しよう"));
		ArrayList<String> response2 = new ArrayList<>(Arrays.asList("(…無視)","指輪(ㇲッ…)","ママに相談するわ"));
		return new Girl("ことり",talk,image, response1, response2);
		
	}
}
