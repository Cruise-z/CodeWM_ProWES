"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision, handle_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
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
        
        This method initializes the game state, processes events,
        updates game objects, and renders the screen until the game ends.
        """
        self.running = True
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Constrain paddle to screen bounds
            self.paddle.constrain_to_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Check for collisions with walls
            self._handle_wall_collisions()
            
            # Check for collisions with paddle
            if check_collision(self.ball, self.paddle):
                handle_paddle_collision(self.ball, self.paddle)
            
            # Check for collisions with bricks
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if check_collision(self.ball, brick):
                    handle_ball_collision(self.ball, brick)
                    self.score.update(10)
                    break  # Only handle first collision per frame
            
            # Check if ball is below paddle (lose life)
            if self.ball.y > self.screen_height:
                self.score.lose_life()
                if self.score.has_lives_left():
                    # Reset ball position
                    self.ball.reset_position(self.screen_width // 2, self.screen_height - 50)
                    self.ball.set_velocity(0, -5)
                else:
                    # Game over
                    self.running = False
            
            # Check if all bricks are destroyed (win condition)
            destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed)
            if self.score.is_game_won(len(self.bricks), destroyed_bricks):
                # Win condition - could show win screen here
                self.running = False
            
            # Draw everything
            self._draw()
            
            # Control game speed
            clock.tick(60)
        
        # Quit Pygame when game ends
        pygame.quit()

    def _handle_wall_collisions(self) -> None:
        """Handle ball collisions with screen walls."""
        # Left wall
        if self.ball.x - self.ball.radius <= 0:
            self.ball.x = self.ball.radius
            self.ball.bounce(horizontal=True)
        
        # Right wall
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.x = self.screen_width - self.ball.radius
            self.ball.bounce(horizontal=True)
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.y = self.ball.radius
            self.ball.bounce(vertical=True)

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black background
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
            self.paddle.get_rect()
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.get_rect()
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()