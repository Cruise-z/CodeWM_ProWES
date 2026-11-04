"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the various game entities,
and handles the overall game state management.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game loop, updates game entities, and handles
    game state transitions including win/loss conditions.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle: Paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 50.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score: Score = Score()
        
        # Game state
        self.running: bool = True
        self.game_over: bool = False
        self.win: bool = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method executes the game loop until the game is over.
        It handles updates, input processing, and rendering.
        """
        while self.running and not self.game_over:
            self._update()
            self._handle_collisions()
            
            # Check win condition
            if self._check_win_condition():
                self.game_over = True
                self.win = True
                break
            
            # Check loss condition (ball goes below paddle)
            if self.ball.y > self.screen_height:
                self.game_over = True
                self.win = False
                break

    def _update(self) -> None:
        """
        Update game state.
        
        This method updates the positions of game entities and handles
        basic game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would handle input)
        # For now, we'll just keep it in place for testing purposes
        pass

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and various game elements
        and applies appropriate responses.
        """
        # Ball and wall collisions
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.bounce('horizontal')
        if self.ball.y <= self.ball.radius:
            self.ball.bounce('vertical')
        
        # Ball and paddle collision
        if (self.ball.y + self.ball.radius >= self.paddle.y and
            self.ball.x >= self.paddle.x and
            self.ball.x <= self.paddle.x + self.paddle.width):
            self.ball.bounce('vertical')
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)

    def _check_win_condition(self) -> bool:
        """
        Check if all bricks have been destroyed.
        
        Returns:
            bool: True if all bricks are destroyed, False otherwise
        """
        for brick in self.bricks:
            if not brick.destroyed:
                return False
        return True