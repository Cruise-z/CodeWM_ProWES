"""Orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.running = False
        
        # Initialize game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        self.lives = 3
        self.initialize_bricks()

    def initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        self.running = True
        
        # Start the ball
        self.ball.start_moving(45)  # Start at 45 degrees
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def update(self) -> None:
        """Update the game state."""
        # Move the ball
        self.ball.move()
        
        # Check collisions
        self.check_collisions()
        
        # Check if ball is out of bounds
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.start_moving(45)

    def check_collisions(self) -> None:
        """Check for collisions between game objects."""
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if len([b for b in self.bricks if not b.is_destroyed]) == 0:
            self.running = False

    def render(self) -> None:
        """Render all game objects to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            pygame.Rect(
                int(self.paddle.x),
                int(self.paddle.y),
                self.paddle.width,
                self.paddle.height
            )
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        brick.width,
                        brick.height
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update the display
        pygame.display.flip()