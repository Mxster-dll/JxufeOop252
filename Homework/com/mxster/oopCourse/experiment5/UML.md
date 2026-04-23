# UML 图若干

## StopWatch

``` mermaid
---
config:
  theme: base
  themeCSS: |
    .node rect,
    .node circle,
    .node ellipse,
    .node polygon,
    .node path,
    .classGroup rect,
    .cluster rect {
      rx: 8px !important;
      ry: 8px !important;
    }
    .classGroup line {
      stroke: #a0a0a0 !important;
    }
    .classGroup .classTitle {
      font-weight: 600 !important;
    }
    .classGroup text {
      font-size: 13px !important;
    }
  themeVariables:
    darkMode: true                           # 🔑 开启暗色模式

    # ===== 基础背景 =====
    background: "#202020"                    # WinUI 暗色背景
    mainBkg: "#2d2d2d"                       # 主节点背景
    secondBkg: "#383838"                     # 次节点背景

    # ===== 主色调（暗色模式下略微调整）=====
    primaryColor: "#60cdff"                  # WinUI 暗色强调蓝
    primaryBorderColor: "#3aa0d4"            # 强调色边框
    primaryTextColor: "#000000"              # 强调色节点上的黑色文字

    # ===== 文字颜色 =====
    textColor: "#ffffff"                     # WinUI 暗色主文本色
    lineColor: "#a0a0a0"                     # 连接线颜色

    # ===== 辅助节点配色 =====
    secondaryColor: "#3a3a3a"                # 次要节点背景
    tertiaryColor: "#333333"                 # 第三级节点背景

    # ===== 簇/分组 =====
    clusterBkg: "#2a2a2a"                    # 分组背景
    clusterBorder: "#4a4a4a"                 # 分组边框

    # ===== 注释框 =====
    noteBkgColor: "#3d3520"                  # 注释背景
    noteBorderColor: "#5c4e2e"               # 注释边框
    noteTextColor: "#ffffff"                 # 注释文字

    # ===== 时序图专用变量 =====
    actorBkg: "#3a3a3a"                      # Actor 背景
    actorBorder: "#5a5a5a"                   # Actor 边框
    actorTextColor: "#ffffff"                # Actor 文字
    actorLineColor: "#a0a0a0"                # Actor 生命线

    signalColor: "#a0a0a0"                   # 信号箭头颜色
    signalTextColor: "#ffffff"               # 信号文字颜色

    labelBoxBkgColor: "#3a3a3a"              # 标签框背景
    labelBoxBorderColor: "#5a5a5a"           # 标签框边框
    labelTextColor: "#ffffff"                # 标签文字

    loopTextColor: "#ffffff"                 # 循环文字

    activationBorderColor: "#60cdff"         # 激活框边框
    activationBkgColor: "#1a3a4a"            # 激活框背景

    sequenceNumberColor: "#000000"           # 序列号颜色

    # ===== 类图专用 =====
    classText: "#ffffff"                     # 类文字

    # ===== 甘特图 =====
    sectionBkgColor: "#3a3a3a"               # 节背景
    altSectionBkgColor: "#333333"            # 交替节背景
    sectionBkgColor2: "#3a3a3a"              # 第二层节背景
    taskBkgColor: "#60cdff"                  # 任务条背景
    taskBorderColor: "#3aa0d4"               # 任务条边框
    taskTextColor: "#000000"                 # 任务条文字
    taskTextLightColor: "#000000"            # 任务条浅色文字
    taskTextOutsideColor: "#ffffff"          # 任务条外部文字
    taskTextClickableColor: "#60cdff"        # 可点击任务文字
    activeTaskBkgColor: "#60cdff"            # 活动任务背景
    activeTaskBorderColor: "#3aa0d4"         # 活动任务边框
    gridColor: "#4a4a4a"                     # 网格线颜色
    doneTaskBkgColor: "#5a5a5a"              # 已完成任务背景
    doneTaskBorderColor: "#3a3a3a"           # 已完成任务边框
    critBkgColor: "#ff99a4"                  # 关键任务背景（暗色错误红）
    critBorderColor: "#cc7780"               # 关键任务边框
    todayLineColor: "#ff99a4"                # 今日线颜色

    # ===== 饼图 =====
    pie1: "#60cdff"                          # 强调蓝
    pie2: "#8fd7ff"                          # 浅强调蓝
    pie3: "#a0a0a0"                          # 中性灰
    pie4: "#5a5a5a"                          # 浅灰
    pie5: "#3aa0d4"                          # 深蓝
    pie6: "#3a3a3a"                          # 背景灰
    pie7: "#4a4a4a"                          # 边框灰
    pie8: "#333333"                          # 浅背景灰
    pie9: "#ffffff"                          # 深文本色
    pie10: "#ff99a4"                         # 错误红
    pie11: "#6ccb8b"                         # 成功绿
    pie12: "#f7b064"                         # 警告橙

    # ===== 节点样式 =====
    nodeBorder: "#a0a0a0"                    # 节点边框
    nodeTextColor: "#ffffff"                 # 节点文字

    # ===== 其他 =====
    fontFamily: "'Cascadia Code', Consolas, '霞鹜文楷', '仓耳今楷01'"
    fontSize: "14px"
---
classDiagram
    class StopWatch{
        -startTime: long
        -endTime: long

        +StopWatch()    

        +getStartTime() long
        +getEndTime() long

        +start() void
        +stop() void

        +getElapsedTime() long
    }
```

## Fan

``` mermaid
---
config:
  theme: base
  themeCSS: |
    .node rect,
    .node circle,
    .node ellipse,
    .node polygon,
    .node path,
    .classGroup rect,
    .cluster rect {
      rx: 8px !important;
      ry: 8px !important;
    }
    .classGroup line {
      stroke: #a0a0a0 !important;
    }
    .classGroup .classTitle {
      font-weight: 600 !important;
    }
    .classGroup text {
      font-size: 13px !important;
    }
  themeVariables:
    darkMode: true                           # 🔑 开启暗色模式

    # ===== 基础背景 =====
    background: "#202020"                    # WinUI 暗色背景
    mainBkg: "#2d2d2d"                       # 主节点背景
    secondBkg: "#383838"                     # 次节点背景

    # ===== 主色调（暗色模式下略微调整）=====
    primaryColor: "#60cdff"                  # WinUI 暗色强调蓝
    primaryBorderColor: "#3aa0d4"            # 强调色边框
    primaryTextColor: "#000000"              # 强调色节点上的黑色文字

    # ===== 文字颜色 =====
    textColor: "#ffffff"                     # WinUI 暗色主文本色
    lineColor: "#a0a0a0"                     # 连接线颜色

    # ===== 辅助节点配色 =====
    secondaryColor: "#3a3a3a"                # 次要节点背景
    tertiaryColor: "#333333"                 # 第三级节点背景

    # ===== 簇/分组 =====
    clusterBkg: "#2a2a2a"                    # 分组背景
    clusterBorder: "#4a4a4a"                 # 分组边框

    # ===== 注释框 =====
    noteBkgColor: "#3d3520"                  # 注释背景
    noteBorderColor: "#5c4e2e"               # 注释边框
    noteTextColor: "#ffffff"                 # 注释文字

    # ===== 时序图专用变量 =====
    actorBkg: "#3a3a3a"                      # Actor 背景
    actorBorder: "#5a5a5a"                   # Actor 边框
    actorTextColor: "#ffffff"                # Actor 文字
    actorLineColor: "#a0a0a0"                # Actor 生命线

    signalColor: "#a0a0a0"                   # 信号箭头颜色
    signalTextColor: "#ffffff"               # 信号文字颜色

    labelBoxBkgColor: "#3a3a3a"              # 标签框背景
    labelBoxBorderColor: "#5a5a5a"           # 标签框边框
    labelTextColor: "#ffffff"                # 标签文字

    loopTextColor: "#ffffff"                 # 循环文字

    activationBorderColor: "#60cdff"         # 激活框边框
    activationBkgColor: "#1a3a4a"            # 激活框背景

    sequenceNumberColor: "#000000"           # 序列号颜色

    # ===== 类图专用 =====
    classText: "#ffffff"                     # 类文字

    # ===== 甘特图 =====
    sectionBkgColor: "#3a3a3a"               # 节背景
    altSectionBkgColor: "#333333"            # 交替节背景
    sectionBkgColor2: "#3a3a3a"              # 第二层节背景
    taskBkgColor: "#60cdff"                  # 任务条背景
    taskBorderColor: "#3aa0d4"               # 任务条边框
    taskTextColor: "#000000"                 # 任务条文字
    taskTextLightColor: "#000000"            # 任务条浅色文字
    taskTextOutsideColor: "#ffffff"          # 任务条外部文字
    taskTextClickableColor: "#60cdff"        # 可点击任务文字
    activeTaskBkgColor: "#60cdff"            # 活动任务背景
    activeTaskBorderColor: "#3aa0d4"         # 活动任务边框
    gridColor: "#4a4a4a"                     # 网格线颜色
    doneTaskBkgColor: "#5a5a5a"              # 已完成任务背景
    doneTaskBorderColor: "#3a3a3a"           # 已完成任务边框
    critBkgColor: "#ff99a4"                  # 关键任务背景（暗色错误红）
    critBorderColor: "#cc7780"               # 关键任务边框
    todayLineColor: "#ff99a4"                # 今日线颜色

    # ===== 饼图 =====
    pie1: "#60cdff"                          # 强调蓝
    pie2: "#8fd7ff"                          # 浅强调蓝
    pie3: "#a0a0a0"                          # 中性灰
    pie4: "#5a5a5a"                          # 浅灰
    pie5: "#3aa0d4"                          # 深蓝
    pie6: "#3a3a3a"                          # 背景灰
    pie7: "#4a4a4a"                          # 边框灰
    pie8: "#333333"                          # 浅背景灰
    pie9: "#ffffff"                          # 深文本色
    pie10: "#ff99a4"                         # 错误红
    pie11: "#6ccb8b"                         # 成功绿
    pie12: "#f7b064"                         # 警告橙

    # ===== 节点样式 =====
    nodeBorder: "#a0a0a0"                    # 节点边框
    nodeTextColor: "#ffffff"                 # 节点文字

    # ===== 其他 =====
    fontFamily: "'Cascadia Code', Consolas, '霞鹜文楷', '仓耳今楷01'"
    fontSize: "14px"
---
classDiagram
    class Fan {
        +SLOW: int\$
        +MEDIUM: int\$
        +FAST: int\$

        -speed: int
        -on: boolean
        -radius: double
        -color: String

        +Fan()
        +toString(): String

        +getSpeed(): int
        +setSpeed(speed: int)

        +isOn(): boolean
        +setOn(on: boolean)

        +getRadius(): double
        +setRadius(radius: double)

        +getColor(): String
        +setColor(color: String)
    }
```

## RegularPolygon

``` mermaid
---
config:
  theme: base
  themeCSS: |
    .node rect,
    .node circle,
    .node ellipse,
    .node polygon,
    .node path,
    .classGroup rect,
    .cluster rect {
      rx: 8px !important;
      ry: 8px !important;
    }
    .classGroup line {
      stroke: #a0a0a0 !important;
    }
    .classGroup .classTitle {
      font-weight: 600 !important;
    }
    .classGroup text {
      font-size: 13px !important;
    }
  themeVariables:
    darkMode: true                           # 🔑 开启暗色模式

    # ===== 基础背景 =====
    background: "#202020"                    # WinUI 暗色背景
    mainBkg: "#2d2d2d"                       # 主节点背景
    secondBkg: "#383838"                     # 次节点背景

    # ===== 主色调（暗色模式下略微调整）=====
    primaryColor: "#60cdff"                  # WinUI 暗色强调蓝
    primaryBorderColor: "#3aa0d4"            # 强调色边框
    primaryTextColor: "#000000"              # 强调色节点上的黑色文字

    # ===== 文字颜色 =====
    textColor: "#ffffff"                     # WinUI 暗色主文本色
    lineColor: "#a0a0a0"                     # 连接线颜色

    # ===== 辅助节点配色 =====
    secondaryColor: "#3a3a3a"                # 次要节点背景
    tertiaryColor: "#333333"                 # 第三级节点背景

    # ===== 簇/分组 =====
    clusterBkg: "#2a2a2a"                    # 分组背景
    clusterBorder: "#4a4a4a"                 # 分组边框

    # ===== 注释框 =====
    noteBkgColor: "#3d3520"                  # 注释背景
    noteBorderColor: "#5c4e2e"               # 注释边框
    noteTextColor: "#ffffff"                 # 注释文字

    # ===== 时序图专用变量 =====
    actorBkg: "#3a3a3a"                      # Actor 背景
    actorBorder: "#5a5a5a"                   # Actor 边框
    actorTextColor: "#ffffff"                # Actor 文字
    actorLineColor: "#a0a0a0"                # Actor 生命线

    signalColor: "#a0a0a0"                   # 信号箭头颜色
    signalTextColor: "#ffffff"               # 信号文字颜色

    labelBoxBkgColor: "#3a3a3a"              # 标签框背景
    labelBoxBorderColor: "#5a5a5a"           # 标签框边框
    labelTextColor: "#ffffff"                # 标签文字

    loopTextColor: "#ffffff"                 # 循环文字

    activationBorderColor: "#60cdff"         # 激活框边框
    activationBkgColor: "#1a3a4a"            # 激活框背景

    sequenceNumberColor: "#000000"           # 序列号颜色

    # ===== 类图专用 =====
    classText: "#ffffff"                     # 类文字

    # ===== 甘特图 =====
    sectionBkgColor: "#3a3a3a"               # 节背景
    altSectionBkgColor: "#333333"            # 交替节背景
    sectionBkgColor2: "#3a3a3a"              # 第二层节背景
    taskBkgColor: "#60cdff"                  # 任务条背景
    taskBorderColor: "#3aa0d4"               # 任务条边框
    taskTextColor: "#000000"                 # 任务条文字
    taskTextLightColor: "#000000"            # 任务条浅色文字
    taskTextOutsideColor: "#ffffff"          # 任务条外部文字
    taskTextClickableColor: "#60cdff"        # 可点击任务文字
    activeTaskBkgColor: "#60cdff"            # 活动任务背景
    activeTaskBorderColor: "#3aa0d4"         # 活动任务边框
    gridColor: "#4a4a4a"                     # 网格线颜色
    doneTaskBkgColor: "#5a5a5a"              # 已完成任务背景
    doneTaskBorderColor: "#3a3a3a"           # 已完成任务边框
    critBkgColor: "#ff99a4"                  # 关键任务背景（暗色错误红）
    critBorderColor: "#cc7780"               # 关键任务边框
    todayLineColor: "#ff99a4"                # 今日线颜色

    # ===== 饼图 =====
    pie1: "#60cdff"                          # 强调蓝
    pie2: "#8fd7ff"                          # 浅强调蓝
    pie3: "#a0a0a0"                          # 中性灰
    pie4: "#5a5a5a"                          # 浅灰
    pie5: "#3aa0d4"                          # 深蓝
    pie6: "#3a3a3a"                          # 背景灰
    pie7: "#4a4a4a"                          # 边框灰
    pie8: "#333333"                          # 浅背景灰
    pie9: "#ffffff"                          # 深文本色
    pie10: "#ff99a4"                         # 错误红
    pie11: "#6ccb8b"                         # 成功绿
    pie12: "#f7b064"                         # 警告橙

    # ===== 节点样式 =====
    nodeBorder: "#a0a0a0"                    # 节点边框
    nodeTextColor: "#ffffff"                 # 节点文字

    # ===== 其他 =====
    fontFamily: "'Cascadia Code', Consolas, '霞鹜文楷', '仓耳今楷01'"
    fontSize: "14px"
---
classDiagram
    class RegularPolygon {
        -n: int
        -side: double

        -x: double
        -y: double

        +RegularPolygon()
        +RegularPolygon(n: int, side: double)
        +RegularPolygon(n: int, side: double, x: double, y: double)

        +getN(): int
        +setN(n: int) void

        +getSide(): double
        +setSide(side: double) void

        +getX(): double
        +setX(x: double) void

        +getY(): double
        +setY(y: double) void

        +getPerimeter(): double
        +getArea(): double
    }
```
