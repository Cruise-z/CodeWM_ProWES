"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game objects, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.lives = 3
        self.running = False
        
        # Initialize game objects
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball-paddle collision
        if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
            self.ball.bounce('vertical')
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.get_rect(), brick.get_rect()):
                brick.destroy()
                self.ball.bounce('vertical')
                break  # Only handle one collision per frame
                
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball out of bounds (lose a life)
        if self.ball.y + self.ball.radius > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0
            
    def _update_game_state(self) -> None:
        """Update game state including score and win/loss conditions."""
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.running = False
            
        # Check lose condition
        if self.score.is_loss(self.lives):
            self.running = False
            
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, updating positions,
        handling collisions, and managing game state until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # Simple frame rate control (in a real game this would be more sophisticated)
            # For now, just simulate a basic update cycle
            pass