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
    
    This class manages the game loop, updates game objects, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            width (int): Screen width in pixels, defaults to 800
            height (int): Screen height in pixels, defaults to 600
        """
        self.width = width
        self.height = height
        
        # Initialize game objects
        self.ball = Ball(x=width // 2, y=height // 2)
        self.paddle = Paddle(
            x=width // 2 - 40,
            y=height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x=x, y=y))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        Checks for collisions between the ball and paddle, bricks,
        and walls, then responds appropriately.
        """
        # Get ball and paddle rectangles for collision checks
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        # Check collision with paddle
        if check_collision(ball_rect, paddle_rect):
            # Bounce ball vertically when hitting paddle
            self.ball.bounce(vertical=True)
            
        # Check collisions with bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only process first collision to avoid multiple bounces
                    
        # Check wall collisions
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall (game over condition)
        if self.ball.y + self.ball.radius >= self.height:
            self.game_over = True
            
    def _update_game_state(self) -> None:
        """
        Update the game state including score and win/loss conditions.
        """
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.win = True
            self.game_over = True
            
        # Check loss condition
        if self.score.is_loss():
            self.game_over = True
            
    def _reset_ball_position(self) -> None:
        """
        Reset the ball to the center of the screen.
        """
        self.ball.reset_position(
            x=self.width // 2,
            y=self.height // 2
        )
        
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game result.
        """
        self.running = True
        self._reset_ball_position()
        
        while self.running and not self.game_over:
            # Handle input (in a real implementation, this would come from pygame events)
            # For now, we'll simulate paddle movement
            self.paddle.move(1)  # Move right for demonstration
            self.paddle.constrain_to_bounds(0, self.width, 0, self.height)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # In a real implementation, this would be replaced with actual rendering
            # For testing purposes, we'll just print the current state
            # print(f"Ball: ({self.ball.x:.1f}, {self.ball.y:.1f})")
            # print(f"Score: {self.score.get_score()}")
            
        # Determine final result
        if self.win:
            return "Congratulations! You won!"
        else:
            return "Game Over! Try again."