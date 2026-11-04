"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gaming experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates all game entities and rules.
    
    This class manages the game loop, handles user input, updates game state,
    and determines win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen in pixels.
            screen_height (int): Height of the game screen in pixels.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (
                    255 if row % 3 == 0 else 0,
                    255 if row % 3 == 1 else 0,
                    255 if row % 3 == 2 else 0
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score system
        self.score = Score(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the Pygame environment, handles events,
        updates game state, and renders the game until the game ends.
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
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving the ball, checking collisions, updating scores,
        and handling win/loss conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Wall collision detection (left/right/top)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Paddle collision detection
        if check_collision(self.ball, self.paddle):
            # Calculate bounce angle based on where the ball hits the paddle
            paddle_center = self.paddle.get_center_x()
            ball_center = self.ball.x
            offset = (ball_center - paddle_center) / (self.paddle.width / 2)
            # Adjust vertical speed based on where the ball hits the paddle
            self.ball.speed_y = -abs(self.ball.speed_y)  # Always bounce up
            self.ball.speed_x = offset * 5  # Add some horizontal deflection
        
        # Brick collision detection
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                bricks_to_destroy.append(brick)
                self.ball.bounce('vertical')  # Bounce off brick
        
        # Destroy bricks and update score
        if bricks_to_destroy:
            for brick in bricks_to_destroy:
                brick.destroy()
            self.score.update(len(bricks_to_destroy))
        
        # Check win condition
        if self.score.is_win():
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen (pygame.Surface): The Pygame surface to draw on.
        """
        # Clear screen
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()