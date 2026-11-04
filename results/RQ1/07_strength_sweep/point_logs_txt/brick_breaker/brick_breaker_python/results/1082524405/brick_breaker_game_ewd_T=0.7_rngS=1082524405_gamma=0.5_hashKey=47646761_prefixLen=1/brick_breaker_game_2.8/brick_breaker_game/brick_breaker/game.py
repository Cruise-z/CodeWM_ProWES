"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game flow, including initializing game components,
handling the main game loop, and coordinating interactions between game entities.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, coordinates interactions between
    game entities, and controls the main game loop.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default screen size and create game components.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle: Paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks (in a grid pattern)
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score tracking
        self.score: Score = Score()
        
        # Game state flags
        self.running: bool = False
        self.game_over: bool = False
        self.win: bool = False
    
    def _create_bricks(self) -> None:
        """
        Create a grid of bricks at the top of the screen.
        """
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Ball-wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce("horizontal")
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce("vertical")
        
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce("vertical")
        
        # Ball-brick collisions
        destroyed_bricks = 0
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce("vertical")
                self.score.update(10)
                destroyed_bricks += 1
        
        # Check win condition
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.win = True
            self.game_over = True
    
    def _handle_input(self) -> None:
        """
        Process player input (placeholder for actual input handling).
        """
        # In a real implementation, this would handle keyboard input
        # For now, we'll keep the paddle stationary
        pass
    
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the outcome of the game ("win" or "lose")
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        # Simple game loop
        while self.running and not self.game_over:
            # Handle input
            self._handle_input()
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check loss condition (ball falls below screen)
            if self.ball.y > self.screen_height:
                self.game_over = True
                self.win = False
            
            # For demo purposes, break after a few iterations
            # In a real implementation, this would continue until game_over is True
            break
        
        # Return game result
        if self.win:
            return "win"
        else:
            return "lose"