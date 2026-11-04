"""
Game orchestration module for the Brick Breaker game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates all game components.
    
    This class handles the game loop, updates game state, and manages
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = (screen_width - brick_padding) // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                # Alternate colors for visual appeal
                color = (
                    255 if row % 3 == 0 else 0,
                    255 if row % 3 == 1 else 0,
                    255 if row % 3 == 2 else 0
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the window is closed or the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            if not self.game_over and not self.win:
                # Update game state
                self._update()
            
            # Render everything
            self._render(screen)
            
            # Cap the frame rate
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a simple AI for demo purposes)
        # In a real implementation, this would respond to user input
        if self.ball.x < self.paddle.x:
            self.paddle.move('left', self.screen_width)
        elif self.ball.x > self.paddle.x:
            self.paddle.move('right', self.screen_width)
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check if ball fell below screen
        if self.ball.y > self.screen_height:
            self.game_over = True
        
        # Check paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = handle_ball_collision(self.ball.rect, self.paddle.rect, 'paddle')
            self.ball.bounce(bounce_direction)
        
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.score.update(10)
                bounce_direction = handle_ball_collision(self.ball.rect, brick.rect, 'brick')
                self.ball.bounce(bounce_direction)
                break  # Only handle one collision per frame for simplicity
        
        # Check if all bricks are destroyed
        if all(brick.destroyed for brick in self.bricks):
            self.win = True

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill background
        screen.fill((0, 0, 0))
        
        # Draw game objects
        if not self.game_over and not self.win:
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
        else:
            # Game over or win screen
            font = pygame.font.Font(None, 72)
            if self.win:
                text = font.render("You Win!", True, (0, 255, 0))
            else:
                text = font.render("Game Over", True, (255, 0, 0))
            
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            screen.blit(text, text_rect)
            
            # Show final score
            score_font = pygame.font.Font(None, 36)
            score_text = score_font.render(f"Final Score: {self.score.value}", True, (255, 255, 255))
            score_rect = score_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 60))
            screen.blit(score_text, score_rect)
        
        pygame.display.flip()