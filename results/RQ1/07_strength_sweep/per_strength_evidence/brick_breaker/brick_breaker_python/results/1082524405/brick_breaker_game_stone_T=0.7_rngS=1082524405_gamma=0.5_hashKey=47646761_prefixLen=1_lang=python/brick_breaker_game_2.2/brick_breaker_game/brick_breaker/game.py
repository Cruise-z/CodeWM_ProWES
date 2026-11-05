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
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, coordinates the ball, paddle, bricks,
    and score tracking, and handles game state transitions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 50
        )
        
        # Create bricks - 8 rows of 10 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 + (row * 5)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating positions,
        checking collisions, and handling game events until the game ends.
        """
        self.running = True
        
        while self.running and not self.game_over:
            # Update game state
            self._update()
            
            # Check win condition
            if self.score.is_win():
                self.win = True
                self.game_over = True
                
        # Game ended
        if self.win:
            print("Congratulations! You've won!")
        else:
            print("Game Over!")

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving entities, checking collisions, and updating scores.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        self._handle_wall_collisions()
        
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check brick collisions
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        Changes ball direction when it hits the left, right, or top walls.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        
        Destroys bricks when hit and changes ball direction appropriately.
        """
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                break  # Only handle one collision per frame for simplicity