"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
"""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, entity management, collision detection,
    and game state transitions.
    """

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
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default positions and properties."""
        # Create ball at center of screen
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create paddle at bottom center
        paddle_x = self.screen_width // 2
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks in a grid pattern
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = 10
        start_x = (self.screen_width - (bricks_per_row * (brick_width + brick_padding))) // 2
        start_y = 50
        
        self.bricks = []
        for row in range(5):
            for col in range(bricks_per_row):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Initialize score
        self.score = Score()

    def _handle_events(self) -> None:
        """Process pygame events including user input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_ball(self) -> None:
        """Update ball position and handle wall collisions."""
        if self.ball is None:
            return
            
        # Move the ball
        self.ball.move()
        
        # Wall collision - left/right
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Wall collision - top
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom boundary - game over
        if self.ball.rect.bottom >= self.screen_height:
            self.score.set_game_lost()

    def _update_paddle(self) -> None:
        """Update paddle position based on user input."""
        if self.paddle is None:
            return
            
        # Handle keyboard input for paddle movement
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self.paddle.move(direction)
        
        # Keep paddle within screen bounds
        if self.paddle.rect.left < 0:
            self.paddle.rect.left = 0
            self.paddle.x = self.paddle.rect.centerx
        elif self.paddle.rect.right > self.screen_width:
            self.paddle.rect.right = self.screen_width
            self.paddle.x = self.paddle.rect.centerx

    def _check_collisions(self) -> None:
        """Check for collisions between entities and handle responses."""
        if self.ball is None or self.paddle is None:
            return
            
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                
        # Check if all bricks are destroyed
        if all(brick.is_destroyed() for brick in self.bricks):
            self.score.set_game_won()

    def _draw_entities(self) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball is not None:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
        # Draw paddle
        if self.paddle is not None:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                self.paddle.rect
            )
            
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.score.is_game_lost():
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Draw win message if needed
        if self.score.is_game_won():
            win_font = pygame.font.Font(None, 72)
            win_text = win_font.render("YOU WIN!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and continuously updates
        the game state, handles events, and renders the display
        until the game is exited.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            if not self.score.is_game_won() and not self.score.is_game_lost():
                self._update_ball()
                self._update_paddle()
                self._check_collisions()
            
            # Render everything
            self._draw_entities()
            
            # Control frame rate
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()