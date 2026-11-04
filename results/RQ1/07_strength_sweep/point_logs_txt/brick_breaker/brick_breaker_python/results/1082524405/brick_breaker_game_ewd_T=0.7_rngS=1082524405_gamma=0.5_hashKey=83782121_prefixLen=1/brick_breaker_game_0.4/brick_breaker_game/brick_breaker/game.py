"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates all game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes all game entities,
    handles user input, updates game state, and renders the game.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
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
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default values."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Create score tracker
        self.score = Score()

    def _handle_events(self) -> None:
        """Handle pygame events like quit and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """Process keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _update_game_state(self) -> None:
        """Update all game entities and check for collisions."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check if ball falls below paddle (lose life)
        if self.ball.y - self.ball.radius > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            bounce_direction = handle_ball_paddle_collision(self.ball, self.paddle)
            self.ball.bounce(bounce_direction)
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                bounce_direction = handle_ball_brick_collision(self.ball, brick)
                self.ball.bounce(bounce_direction)
                brick.destroy()
                break  # Only process one collision per frame
                
        # Update score
        self.score.update(self.bricks)

    def _render(self) -> None:
        """Render all game elements to the screen."""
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
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs until the game is closed
        or the player loses all lives.
        """
        self.running = True
        
        while self.running and not self.score.is_game_over() and not self.score.is_win():
            self._handle_events()
            self._handle_input()
            self._update_game_state()
            self._render()
            self.clock.tick(60)  # Cap at 60 FPS
            
        # Display game over or win message
        font = pygame.font.Font(None, 72)
        if self.score.is_game_over():
            message = "Game Over!"
        elif self.score.is_win():
            message = "You Win!"
        else:
            message = "Game Ended"
            
        message_text = font.render(message, True, (255, 255, 255))
        text_rect = message_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
        self.screen.blit(message_text, text_rect)
        pygame.display.flip()
        
        # Wait a bit before closing
        pygame.time.wait(3000)
        
        # Clean up
        pygame.quit()