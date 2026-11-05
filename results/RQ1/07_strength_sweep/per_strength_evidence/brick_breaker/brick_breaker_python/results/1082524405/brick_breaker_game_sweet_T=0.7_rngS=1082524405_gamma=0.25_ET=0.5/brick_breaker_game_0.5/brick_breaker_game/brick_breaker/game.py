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
    
    This class manages the game loop, updates game objects, and handles
    game state transitions including win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        self.score = Score()
        self.running = False

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and various game objects
        and responds appropriately by bouncing the ball or destroying bricks.
        """
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball collision with paddle
        paddle_rect = (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        ball_rect = (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius,
                     self.ball.radius * 2, self.ball.radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            self.ball.bounce('vertical')
            
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(brick_rect, ball_rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame for simplicity
                    
        # Ball falling below screen (lose condition)
        if self.ball.y - self.ball.radius > self.screen_height:
            # In a real game, this would trigger a loss state
            pass

    def _update_game_state(self) -> None:
        """
        Update the game state including positions and scores.
        
        This method moves the ball, handles collisions, and updates the score.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)

    def run(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game state, runs the main loop until
        the game ends, and returns a result message.
        
        Returns:
            str: A message indicating the game result
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                return "You Win!"
                
        return "Game ended"

    def get_game_objects(self) -> Tuple[Ball, Paddle, List[Brick], Score]:
        """
        Get references to all game objects for external access.
        
        Returns:
            Tuple containing the ball, paddle, bricks, and score
        """
        return (self.ball, self.paddle, self.bricks, self.score)