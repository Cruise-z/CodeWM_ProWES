"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the core game loop and rules.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default screen dimensions and entities.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state flags
        self.running = False
        self.game_over = False
        self.win = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating entities and
        checking for game-ending conditions until the game ends.
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        while self.running and not self.game_over:
            self._update()
            self._check_game_end()
            
        # Final score update
        self.score.update(self.bricks)
        
    def _update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This private method handles the core game logic including:
        - Moving the ball
        - Moving the paddle
        - Checking collisions
        - Updating the score
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        # For this implementation, we'll just move it left and right
        # to demonstrate collision mechanics
        if self.ball.x < self.screen_width / 2:
            self.paddle.move('left', self.screen_width)
        else:
            self.paddle.move('right', self.screen_width)
        
        # Check collisions with walls
        self._handle_wall_collisions()
        
        # Check collisions with paddle
        self._handle_paddle_collision()
        
        # Check collisions with bricks
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with the screen boundaries.
        
        This method checks if the ball hits the left/right/top/bottom
        walls and reverses the appropriate velocity component.
        """
        # Left wall
        if self.ball.x - self.ball.radius <= 0:
            self.ball.bounce('horizontal')
            self.ball.x = self.ball.radius  # Prevent sticking
            
        # Right wall
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            self.ball.x = self.screen_width - self.ball.radius  # Prevent sticking
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            self.ball.y = self.ball.radius  # Prevent sticking
            
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.game_over = True
            self.running = False
            
    def _handle_paddle_collision(self) -> None:
        """
        Handle collision between the ball and the paddle.
        
        This method detects if the ball collides with the paddle and
        responds by bouncing the ball in the appropriate direction.
        """
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            # Determine collision direction and bounce
            direction = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(direction)
            
            # Ensure ball doesn't get stuck in paddle
            if direction == 'vertical':
                # Move ball up to prevent sticking
                self.ball.y = self.paddle.y - self.ball.radius
                
    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        
        This method iterates through all bricks and destroys those
        that collide with the ball, then bounces the ball appropriately.
        """
        ball_rect = self.ball.get_rect()
        
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                
                if check_collision(ball_rect, brick_rect):
                    # Destroy the brick
                    brick.destroy()
                    
                    # Determine collision direction and bounce
                    direction = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(direction)
                    
                    # Break out of loop to avoid multiple collisions in one frame
                    break
                    
    def _check_game_end(self) -> None:
        """
        Check if the game has ended (win or lose conditions).
        
        This method evaluates whether all bricks have been destroyed
        (win condition) or if the ball has fallen below the paddle
        (lose condition).
        """
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.win = True
            self.game_over = True
            self.running = False
            
        # Check lose condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            self.game_over = True
            self.running = False