<mxfile host="app.diagrams.net" agent="Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36" version="26.0.16">
  <diagram name="Page-1" id="ocA7YMw-CWyyOCIb8Urd">
    <mxGraphModel dx="1000" dy="497" grid="1" gridSize="10" guides="1" tooltips="1" connect="1" arrows="1" fold="1" page="1" pageScale="1" pageWidth="850" pageHeight="1100" math="0" shadow="0">
      <root>
        <mxCell id="0" />
        <mxCell id="1" parent="0" />
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-1" value="In-game chat" style="shape=umlFrame;whiteSpace=wrap;html=1;pointerEvents=0;" vertex="1" parent="1">
          <mxGeometry x="190" y="110" width="470" height="310" as="geometry" />
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-2" value="Player" style="shape=umlActor;verticalLabelPosition=bottom;verticalAlign=top;html=1;" vertex="1" parent="1">
          <mxGeometry x="90" y="170" width="30" height="60" as="geometry" />
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-11" value="In-game chat interface" style="ellipse;whiteSpace=wrap;html=1;" vertex="1" parent="1">
          <mxGeometry x="270" y="220" width="120" height="80" as="geometry" />
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-12" value="SecondPlayer" style="shape=umlActor;verticalLabelPosition=bottom;verticalAlign=top;html=1;outlineConnect=0;" vertex="1" parent="1">
          <mxGeometry x="90" y="290" width="30" height="60" as="geometry" />
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-13" value="Chat Server" style="shape=umlActor;verticalLabelPosition=bottom;verticalAlign=top;html=1;outlineConnect=0;" vertex="1" parent="1">
          <mxGeometry x="720" y="230" width="30" height="60" as="geometry" />
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-14" value="" style="endArrow=none;html=1;rounded=0;" edge="1" parent="1" source="igyWcLT9oR4yw_Q7GZvv-2" target="igyWcLT9oR4yw_Q7GZvv-11">
          <mxGeometry width="50" height="50" relative="1" as="geometry">
            <mxPoint x="220" y="250" as="sourcePoint" />
            <mxPoint x="270" y="200" as="targetPoint" />
          </mxGeometry>
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-15" value="" style="endArrow=none;html=1;rounded=0;entryX=0;entryY=0.5;entryDx=0;entryDy=0;" edge="1" parent="1" source="igyWcLT9oR4yw_Q7GZvv-12" target="igyWcLT9oR4yw_Q7GZvv-11">
          <mxGeometry width="50" height="50" relative="1" as="geometry">
            <mxPoint x="230" y="270" as="sourcePoint" />
            <mxPoint x="482" y="316" as="targetPoint" />
          </mxGeometry>
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-16" value="" style="endArrow=none;html=1;rounded=0;exitX=1;exitY=0.5;exitDx=0;exitDy=0;" edge="1" parent="1" source="igyWcLT9oR4yw_Q7GZvv-18" target="igyWcLT9oR4yw_Q7GZvv-13">
          <mxGeometry width="50" height="50" relative="1" as="geometry">
            <mxPoint x="580" y="260" as="sourcePoint" />
            <mxPoint x="832" y="306" as="targetPoint" />
          </mxGeometry>
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-18" value="Chat Filtering" style="ellipse;whiteSpace=wrap;html=1;" vertex="1" parent="1">
          <mxGeometry x="490" y="220" width="120" height="80" as="geometry" />
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-25" value="" style="html=1;verticalAlign=bottom;endArrow=open;dashed=1;endSize=8;curved=0;rounded=0;entryX=0;entryY=0.5;entryDx=0;entryDy=0;exitX=1;exitY=0.5;exitDx=0;exitDy=0;" edge="1" parent="1" source="igyWcLT9oR4yw_Q7GZvv-11" target="igyWcLT9oR4yw_Q7GZvv-18">
          <mxGeometry relative="1" as="geometry">
            <mxPoint x="470" y="360" as="sourcePoint" />
            <mxPoint x="390" y="360" as="targetPoint" />
          </mxGeometry>
        </mxCell>
        <mxCell id="igyWcLT9oR4yw_Q7GZvv-26" value="contains" style="html=1;verticalAlign=bottom;endArrow=open;dashed=1;endSize=8;curved=0;rounded=0;" edge="1" parent="1">
          <mxGeometry relative="1" as="geometry">
            <mxPoint x="470" y="260" as="sourcePoint" />
            <mxPoint x="390" y="260" as="targetPoint" />
          </mxGeometry>
        </mxCell>
      </root>
    </mxGraphModel>
  </diagram>
</mxfile>
