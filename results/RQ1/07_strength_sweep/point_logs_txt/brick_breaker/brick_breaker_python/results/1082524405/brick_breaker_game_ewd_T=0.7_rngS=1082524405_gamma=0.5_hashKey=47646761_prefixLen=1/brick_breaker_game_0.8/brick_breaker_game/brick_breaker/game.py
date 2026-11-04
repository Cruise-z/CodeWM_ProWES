"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and cleanup.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2, 10, 10)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30, 80, 10)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop including event processing,
        updating game state, and rendering.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-5)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(5)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        self._handle_wall_collisions()
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick) and brick.is_active:
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
        
        # Check if ball is lost (went below screen)
        if self.ball.rect.y > self.screen_height:
            self.score.lose_life()
            if not self.score.is_game_over():
                # Reset ball position
                self.ball.rect.x = self.screen_width // 2
                self.ball.rect.y = self.screen_height // 2
                self.ball._velocity_x = 4.0
                self.ball._velocity_y = -4.0
                self.ball._speed_multiplier = 1.0
            else:
                self.running = False
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if not brick.is_active)
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.running = False

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with screen walls."""
        # Left and right walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce("horizontal")
        
        # Top wall
        if self.ball.rect.top <= 0:
            self.ball.bounce("vertical")

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.rect(self.screen, (255, 255, 255), self.ball.rect)
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (0, 255, 0), self.paddle.rect)
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.is_active:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(self.score.get_display_string(), True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()