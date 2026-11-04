"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, get_collision_direction
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game entities, handles
    collisions, and determines game state (win/lose conditions).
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
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
        # Set up score tracking
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """
        Create the initial arrangement of bricks at the top of the screen.
        """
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
        """
        Handle all collision detections and responses in the game.
        """
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    brick.destroy()
                    break  # Only process one collision per frame
                    
    def _update_game_state(self) -> None:
        """
        Update the game state including score and win/loss conditions.
        """
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            self.running = False
            
        # Check loss condition
        if self.score.is_loss(self.ball.y, self.screen_height):
            self.running = False
            
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, runs the game loop,
        and handles game updates until the game ends.
        """
        self.running = True
        
        while self.running:
            # Update game entities
            self.ball.move()
            self._handle_collisions()
            self._update_game_state()
            
            # Simple game state check (in a real implementation,
            # this would involve more complex state management)
            if not self.running:
                break
                
    def get_game_state(self) -> Tuple[List[Brick], Ball, Paddle, Score]:
        """
        Get the current state of the game entities.
        
        Returns:
            Tuple[List[Brick], Ball, Paddle, Score]: Current game state
        """
        return (self.bricks, self.ball, self.paddle, self.score)