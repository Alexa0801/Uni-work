// UndoRedoCommand.h
#pragma once

class UndoRedoCommand {
public:
    virtual ~UndoRedoCommand() = default;
    virtual void undo() = 0;
    virtual void redo() = 0;
};
