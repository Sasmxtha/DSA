class MinStack(object):

    def __init__(self):
        self.l = []
        self.mins = []

    def push(self, value):
        self.l.append(value)

        if not self.mins:
            self.mins.append(value)
        else:
            self.mins.append(min(value, self.mins[-1]))

    def pop(self):
        self.l.pop()
        self.mins.pop()

    def top(self):
        return self.l[-1]

    def getMin(self):
        return self.mins[-1]