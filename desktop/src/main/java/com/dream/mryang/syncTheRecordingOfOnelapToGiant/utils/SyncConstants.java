package com.dream.mryang.syncTheRecordingOfOnelapToGiant.utils;

public class SyncConstants {
    // 登录和活动查询必须共用同一站点，避免活动接口拒绝其他站点签发的 token。
    private static final String ONELAP_BASE_URL = "https://u.onelap.cn";

    /** 顽鹿运动的登录接口地址 */
    public static final String ONELAP_LOGIN_URL = ONELAP_BASE_URL + "/api/login";
    /** 顽鹿运动获取历史活动列表的接口地址 */
    public static final String ONELAP_ACTIVITY_LIST_URL = ONELAP_BASE_URL + "/api/otm/ride_record/list";
    /** 顽鹿运动获取历史活动列表之前要调用的接口地址 */
    public static final String ONELAP_CAPABILITY_LIST_URL = ONELAP_BASE_URL + "/api/otm/ride_record/capability_list";
    /** 顽鹿运动获取活动详情的接口地址前缀（后接活动id） */
    public static final String ONELAP_ACTIVITY_DETAIL_URL = ONELAP_BASE_URL + "/api/otm/ride_record/analysis/";
    /** 顽鹿运动下载FIT文件的接口地址前缀（后接fitUrl的Base64编码） */
    public static final String ONELAP_FIT_DOWNLOAD_URL = ONELAP_BASE_URL + "/api/otm/ride_record/analysis/fit_content/";
    /** 顽鹿运动上传 FIT 文件的接口地址 */
    public static final String ONELAP_UPLOAD_URL = ONELAP_BASE_URL + "/upload/fit";

    /** 捷安特骑行的登录接口地址 */
    public static final String GIANT_LOGIN_URL = "https://ridelife.giant.com.cn/index.php/api/login";
    /** 捷安特骑行同步/上传 FIT 文件的接口地址 */
    public static final String GIANT_UPLOAD_FIT_URL = "https://ridelife.giant.com.cn/index.php/api/upload_fit";
    /** 捷安特骑行已上传文件列表接口（全量，多端去重事实源，见 docs/api/giant.md §3） */
    public static final String GIANT_ALL_UPLOAD_URL = "https://ridelife.giant.com.cn/index.php/api/all_upload";

    /** 捷安特接口要求的设备类型参数 */
    public static final String GIANT_DEVICE = "bike_computer";
    /** 捷安特接口要求的品牌来源参数 */
    public static final String GIANT_BRAND = "onelap";
}
