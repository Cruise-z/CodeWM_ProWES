"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the main game loop, managing the ball, paddle,
bricks, and score while handling user input and game state transitions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_bounce_direction, check_paddle_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        brick_start_y = 50
        
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self.bricks.append(brick)
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()

    def handle_events(self) -> None:
        """Handle user input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """Update game state including positions and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Keep ball in bounds
        if self.ball.rect.left < 0 or self.ball.rect.right > self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top < 0:
            self.ball.bounce(vertical=True)
        
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.rect.bottom > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
        
        # Move the paddle with keyboard input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check collision with paddle
        paddle_collision_result = check_paddle_collision(self.ball.rect, self.paddle.rect)
        if paddle_collision_result != (False, False):
            horizontal_bounce, vertical_bounce = paddle_collision_result
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                if check_collision(self.ball.rect, brick.rect):
                    # Determine bounce direction
                    horizontal_bounce, vertical_bounce = calculate_bounce_direction(
                        self.ball.rect, brick.rect
                    )
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                    brick.destroy()
                    self.score.update(10)
                    break  # Only process one collision per frame for simplicity
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed())
        if self.score.is_game_won(len(self.bricks), destroyed_bricks):
            self.running = False

    def draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game loop, updating and rendering
        the game state until the game ends.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS
        
        # Display game over message
        font = pygame.font.Font(None, 72)
        if self.score.is_game_won(len(self.bricks), 
                                  sum(1 for brick in self.bricks if brick.is_destroyed())):
            text = font.render("You Win!", True, (0, 255, 0))
        else:
            text = font.render("Game Over", True, (255, 0, 0))
        
        text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
        self.screen.blit(text, text_rect)
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(3000)
        
        # Quit Pygame
        pygame.quit()