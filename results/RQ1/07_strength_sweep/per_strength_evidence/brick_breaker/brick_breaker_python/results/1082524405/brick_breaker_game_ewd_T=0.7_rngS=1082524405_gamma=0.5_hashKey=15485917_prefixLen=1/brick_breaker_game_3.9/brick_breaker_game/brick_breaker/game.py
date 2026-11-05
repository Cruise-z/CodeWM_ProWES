"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game lifecycle,
managing the game loop, event handling, updates, and rendering.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2, screen_height - 20)
        
        # Create bricks - 8 rows of 10 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(8):
            for col in range(10):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        
        # Game state tracking
        self.game_over = False
        self.win = False

    def _handle_events(self) -> None:
        """
        Handle pygame events including quit and keyboard input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Get pressed keys for continuous input handling
        keys = pygame.key.get_pressed()
        
        # Paddle movement controls
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move(1)

    def _update(self) -> None:
        """
        Update game state including ball movement, collisions, and score.
        """
        if self.game_over or self.win:
            return
            
        # Move the ball
        self.ball.move()
        
        # Check for wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check for paddle collision
        ball_rect = self.ball.rect
        paddle_rect = self.paddle.rect
        
        if handle_ball_collision(ball_rect, paddle_rect) == (True, True):
            self.ball.bounce(vertical=True)
        
        # Check for brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.rect
                bounce_horizontal, bounce_vertical = handle_ball_collision(ball_rect, brick_rect)
                
                if bounce_horizontal or bounce_vertical:
                    self.ball.bounce(horizontal=bounce_horizontal, vertical=bounce_vertical)
                    brick.destroy()
                    break  # Only handle one collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.win = True
            
        # Check loss condition (ball falls below screen)
        if self.score.is_loss(self.ball.y, self.screen_height):
            self.game_over = True

    def _draw(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over or win message
        if self.game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        elif self.win:
            font = pygame.font.Font(None, 72)
            win_text = font.render("YOU WIN!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, including event handling,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control game speed (60 FPS)
            self.clock.tick(60)
        
        # Clean up pygame resources
        pygame.quit()