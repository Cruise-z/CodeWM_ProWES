"""Game lifecycle orchestration for the brick breaker game."""

from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks - 10 rows of 15 bricks
        self.bricks: List[Brick] = []
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(10):
            for col in range(15):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A message indicating the game has finished.
        """
        # Main game loop
        running = True
        while running:
            # Handle events (in a real implementation, this would process pygame events)
            # For now, we'll simulate basic interactions
            
            # Move the ball
            self.ball.move()
            
            # Check collisions with bricks
            for brick in self.bricks:
                if not brick.is_destroyed and check_collision(self.ball, brick):
                    brick.destroy()
                    self.score.update(10)
                    self.ball.bounce(vertical=True)
                    break  # Only one collision per frame
            
            # Check collision with paddle
            if (self.ball.y + 5 >= self.paddle.y and 
                self.ball.y <= self.paddle.y + self.paddle.height and
                self.ball.x >= self.paddle.x and 
                self.ball.x <= self.paddle.x + self.paddle.width):
                self.ball.bounce(vertical=True)
            
            # Check if ball goes below paddle (loss condition)
            if self.ball.y > 600:
                running = False
            
            # Check if all bricks are destroyed (win condition)
            if all(brick.is_destroyed for brick in self.bricks):
                running = False
        
        return "Game finished"