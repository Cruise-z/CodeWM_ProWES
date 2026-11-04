"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        self.lives = 3
        self.running = False
        
        # Initialize Pygame
        pygame.init()
        
        # Create the screen
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize game objects including ball, paddle, bricks, and score."""
        # Create the ball
        self.ball = Ball(
            position=(self.screen_width // 2, self.screen_height // 2),
            velocity=(4, -4),
            radius=10
        )
        
        # Create the paddle
        self.paddle = Paddle(
            position=(self.screen_width // 2 - 50, self.screen_height - 50),
            width=100,
            height=15,
            color=(255, 255, 255),
            speed=5
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 80
        brick_height = 30
        brick_padding = 10
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                brick = Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height,
                    color=color,
                    points=10
                )
                self.bricks.append(brick)
        
        # Create the score
        self.score = Score()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run ("win" or "lose").
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            self.paddle.move(direction)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            # Wall collisions
            if self.ball.position[0] <= self.ball.radius or \
               self.ball.position[0] >= self.screen_width - self.ball.radius:
                self.ball.bounce(horizontal=True)
            
            if self.ball.position[1] <= self.ball.radius:
                self.ball.bounce(vertical=True)
            
            # Paddle collision
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed():
                    destroyed = handle_ball_brick_collision(self.ball, brick)
                    if destroyed:
                        self.score.update(brick.get_points())
            
            # Check if ball fell below the paddle
            if self.ball.position[1] > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.set_position((self.screen_width // 2, self.screen_height // 2))
                    self.ball.set_velocity((4, -4))
            
            # Check win condition
            bricks_destroyed = sum(1 for brick in self.bricks if brick.is_destroyed())
            if self.score.is_win(bricks_destroyed, len(self.bricks)):
                self.running = False
                return "win"
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Black background
            
            # Draw the ball
            pygame.draw.circle(
                self.screen,
                self.ball.color,
                (int(self.ball.position[0]), int(self.ball.position[1])),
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
                if not brick.is_destroyed():
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw the score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw the lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            # Update the display
            pygame.display.flip()
            
            # Control the frame rate
            clock.tick(60)
        
        # Return appropriate result
        if self.lives <= 0:
            return "lose"
        else:
            return "win"