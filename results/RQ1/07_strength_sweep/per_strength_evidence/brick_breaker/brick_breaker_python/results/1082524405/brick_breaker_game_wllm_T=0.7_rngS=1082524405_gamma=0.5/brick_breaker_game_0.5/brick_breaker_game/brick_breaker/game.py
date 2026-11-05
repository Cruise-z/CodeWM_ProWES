"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game entities, and handles
    game state transitions including win/lose conditions.
    """

    def __init__(self, window_width: float = 800.0, window_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            window_width: Width of the game window (default: 800.0)
            window_height: Height of the game window (default: 600.0)
        """
        self.window_width = window_width
        self.window_height = window_height
        
        # Initialize game entities
        self.ball = Ball(
            x=window_width / 2,
            y=window_height / 2
        )
        
        self.paddle = Paddle(
            x=window_width / 2 - 40,
            y=window_height - 30
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game result.
        """
        self.running = True
        
        while self.running:
            # Handle events (in a real implementation, this would process pygame events)
            # For now, we'll simulate a simple game loop
            
            # Update ball position
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Check win/lose conditions
            if self.score.is_win([b.get_rect() for b in self.bricks], 
                                [b.destroyed for b in self.bricks]):
                self.running = False
                return "You Win!"
                
            if self.score.is_game_over([b.get_rect() for b in self.bricks]):
                self.running = False
                return "Game Over!"
        
        return "Game ended"

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.window_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball and paddle collision
        paddle_rect = (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                    self.ball.radius * 2, self.ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self.ball.bounce('vertical')
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    self.score.update([b.get_rect() for b in self.bricks], 
                                    [b.destroyed for b in self.bricks])
                    break
                    
        # Ball falls below paddle (lose life)
        if self.ball.y > self.window_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.window_width / 2
            self.ball.y = self.window_height / 2
            # Reset ball speed
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0