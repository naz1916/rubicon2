package com.gabriel.drawfx.model;

import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import lombok.Data;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
@Data
public class Drawing {

    private Color color;
    private Color fill;
    private ShapeMode shapeMode = ShapeMode.Rectangle;
    private DrawMode drawMode = DrawMode.Idle;
    List<Shape> shapes;
    public Drawing(){
        shapes = new ArrayList<>();
    }

    public ShapeMode getShapeMode(){
        return shapeMode;
    }

    public DrawMode getDrawMode(){
        return drawMode;
    }

    public Color getColor(){
        return color;
    }
    public Color getFill(){
        return fill;
    }

    public List<Shape> getShapes(){
        return shapes;
    }
    public void setShapeMode(ShapeMode shapeMode){
        this.shapeMode=shapeMode;
    }

    public void setDrawMode(DrawMode drawMode){
        this.drawMode=drawMode;
    }

    public void setColor(Color color){
        this.color=color;
    }

    public void setFill(Color fill){
        this.fill=fill;
    }

    public void setShapes(List<Shape> shapes){
        this.shapes=shapes;
    }
}
