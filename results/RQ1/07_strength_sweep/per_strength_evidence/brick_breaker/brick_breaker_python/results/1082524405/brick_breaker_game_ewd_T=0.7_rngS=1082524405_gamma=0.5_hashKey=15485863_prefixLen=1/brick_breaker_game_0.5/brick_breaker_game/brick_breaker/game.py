"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and orchestrating interactions between game entities.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score tracking. It handles the main game loop and collision detection.
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize the game with default dimensions and entities.
        
        Args:
            width (int): Width of the game window, defaults to 800
            height (int): Height of the game window, defaults to 600
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(x=width // 2, y=height // 2)
        self.paddle = Paddle(x=width // 2 - 40, y=height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False
        
    def _initialize_bricks(self) -> None:
        """Initialize the brick layout for the game."""
        # Create a grid of bricks
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, updating positions,
        checking collisions, and handling game states until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game state
            self._update()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                break
                
            # Check loss condition (simplified for this implementation)
            if self.score.is_loss():
                self.running = False
                break
                
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection, and
        updating the score based on brick destruction.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by input)
        # For now, we'll just keep it in place
        self.paddle.constrain_to_bounds(0, self.width, 0, self.height)
        
        # Check collisions
        self._check_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _check_collisions(self) -> None:
        """
        Check for collisions between the ball and other game entities.
        
        This method checks collisions with the paddle, walls, and bricks,
        and handles appropriate responses like bouncing and brick destruction.
        """
        # Get ball rectangle for collision detection
        ball_rect = self.ball.get_rect()
        
        # Check collision with paddle
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            # Bounce ball vertically when hitting paddle
            self.ball.bounce(vertical=True)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    # Bounce ball in both directions when hitting a brick
                    self.ball.bounce(horizontal=True, vertical=True)
                    break  # Only process one collision per frame
                    
        # Check wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Check ceiling collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball goes below paddle (loss condition)
        if self.ball.y - self.ball.radius > self.height:
            self.score.is_loss()