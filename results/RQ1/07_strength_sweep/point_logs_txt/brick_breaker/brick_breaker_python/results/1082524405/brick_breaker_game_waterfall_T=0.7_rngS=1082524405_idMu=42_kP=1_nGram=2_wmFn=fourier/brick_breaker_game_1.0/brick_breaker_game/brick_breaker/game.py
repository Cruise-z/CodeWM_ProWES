"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game objects, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0, 
                 paddle_speed: float = 8.0, ball_speed_x: float = 5.0, 
                 ball_speed_y: float = -5.0):
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
            paddle_speed: Speed of the paddle movement (default: 8.0)
            ball_speed_x: Initial horizontal speed of the ball (default: 5.0)
            ball_speed_y: Initial vertical speed of the ball (default: -5.0)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((int(screen_width), int(screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            speed_x=ball_speed_x,
            speed_y=ball_speed_y
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 30,
            speed=paddle_speed
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()
        
        # Colors
        self.WHITE = (255, 255, 255)
        self.BLACK = (0, 0, 0)
        self.RED = (255, 0, 0)
        self.GREEN = (0, 255, 0)
        self.BLUE = (0, 0, 255)

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """Handle Pygame events including quit and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Handle continuous key presses for paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _update_ball_position(self) -> None:
        """Update the ball's position and handle boundary collisions."""
        # Move the ball
        self.ball.move()
        
        # Wall collision (left/right)
        if self.ball.x <= 0 or self.ball.x >= self.screen_width - self.ball.radius * 2:
            self.ball.bounce('horizontal')
            
        # Wall collision (top)
        if self.ball.y <= 0:
            self.ball.bounce('vertical')
            
        # Bottom boundary - lose a life
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0

    def _check_collisions(self) -> None:
        """Check for collisions between the ball and other game objects."""
        # Get ball rectangle for collision detection
        ball_rect = (self.ball.x, self.ball.y, self.ball.radius * 2, self.ball.radius * 2)
        
        # Paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    points = brick.destroy()
                    self.score.update(points)
                    self.score.increment_bricks_destroyed()
                    break  # Only process one collision per frame

    def _draw_objects(self) -> None:
        """Draw all game objects on the screen."""
        # Clear screen
        self.screen.fill(self.BLACK)
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            self.WHITE, 
            (int(self.ball.x + self.ball.radius), int(self.ball.y + self.ball.radius)), 
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen, 
            self.WHITE, 
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen, 
                    self.RED, 
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, self.WHITE)
        lives_text = font.render(f"Lives: {self.lives}", True, self.WHITE)
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw win/lose messages
        if self.score.is_win():
            win_text = font.render("You Win!", True, self.GREEN)
            self.screen.blit(win_text, (self.screen_width // 2 - 50, self.screen_height // 2))
        elif self.score.is_loss(self.lives):
            lose_text = font.render("Game Over!", True, self.RED)
            self.screen.blit(lose_text, (self.screen_width // 2 - 70, self.screen_height // 2))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game's execution flow, updating game state
        and rendering graphics until the game ends.
        """
        while self.running:
            self._handle_events()
            
            if not self.score.is_win() and not self.score.is_loss(self.lives):
                self._update_ball_position()
                self._check_collisions()
            
            self._draw_objects()
            self.clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()