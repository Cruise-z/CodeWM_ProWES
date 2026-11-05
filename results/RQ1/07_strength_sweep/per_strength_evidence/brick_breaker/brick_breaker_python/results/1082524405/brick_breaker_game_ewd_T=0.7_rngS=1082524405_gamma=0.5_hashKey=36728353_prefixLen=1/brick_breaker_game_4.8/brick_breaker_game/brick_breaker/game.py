"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle.
    
    This class manages the game loop, initializes game objects, and handles
    the overall game state including collisions, scoring, and win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): The width of the game window. Defaults to 800.
            screen_height (int): The height of the game window. Defaults to 600.
        """
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2, 5, -5)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.game_over = False
        self.winner = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """Run the main game loop."""
        running = True
        
        while running and not self.game_over and not self.winner:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move("left")
            if keys[pygame.K_RIGHT]:
                self.paddle.move("right")
            
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce("horizontal")
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce("vertical")
            
            # Handle paddle collision
            if check_collision(self.ball, self.paddle):
                handle_collision(self.ball, self.paddle)
            
            # Handle brick collisions
            for brick in self.bricks:
                if brick.is_alive and check_brick_collision(self.ball, brick):
                    handle_collision(self.ball, self.paddle, brick)
                    self.score.update(10)
                    break
            
            # Check if ball is out of bounds
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.game_over = True
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2, 5, -5)
            
            # Check win condition
            bricks_destroyed = sum(1 for brick in self.bricks if not brick.is_alive)
            if self.score.is_winner(bricks_destroyed, len(self.bricks)):
                self.winner = True
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Show game over or winner screen
        self._show_end_screen()
        
        # Quit Pygame
        pygame.quit()

    def _draw(self) -> None:
        """Draw all game objects on the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen, 
            (0, 255, 0), 
            (int(self.paddle.x), int(self.paddle.y), self.paddle.width, self.paddle.height)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_alive:
                pygame.draw.rect(
                    self.screen, 
                    (255, 0, 0), 
                    (int(brick.x), int(brick.y), brick.width, brick.height)
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_value()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def _show_end_screen(self) -> None:
        """Display the game over or winner screen."""
        font = pygame.font.Font(None, 72)
        
        if self.winner:
            text = font.render("You Win!", True, (0, 255, 0))
        else:
            text = font.render("Game Over", True, (255, 0, 0))
        
        text_rect = text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
        self.screen.blit(text, text_rect)
        
        pygame.display.flip()
        
        # Wait for a bit before closing
        pygame.time.wait(3000)