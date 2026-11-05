"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinates between game entities,
and implements the core game logic including movement, collision detection,
and scoring.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game lifecycle, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up game clock
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        self.ball_lives = 3
    
    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                points = 10 * (row + 1)
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color, points))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle ball collision with walls
            self._handle_wall_collisions()
            
            # Handle ball collision with paddle
            self._handle_paddle_collision()
            
            # Handle ball collision with bricks
            self._handle_brick_collisions()
            
            # Check if ball is out of bounds
            self._check_ball_out_of_bounds()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()
    
    def _handle_wall_collisions(self) -> None:
        """Handle collisions between the ball and screen walls."""
        # Left and right wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall collision
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
    
    def _handle_paddle_collision(self) -> None:
        """Handle collision between the ball and the paddle."""
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
                self.ball.rect, self.paddle.rect
            )
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
    
    def _handle_brick_collisions(self) -> None:
        """Handle collision between the ball and bricks."""
        bricks_to_remove = []
        
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                # Handle collision with brick
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect, brick.rect
                )
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                # Destroy the brick and update score
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(brick.points)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
    
    def _check_ball_out_of_bounds(self) -> None:
        """Check if the ball has gone below the paddle (lose a life)."""
        if self.ball.rect.top > self.screen_height:
            self.ball_lives -= 1
            if self.ball_lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
                self.ball.rect.x = self.ball.x - self.ball.radius
                self.ball.rect.y = self.ball.y - self.ball.radius
    
    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.ball_lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update the display
        pygame.display.flip()