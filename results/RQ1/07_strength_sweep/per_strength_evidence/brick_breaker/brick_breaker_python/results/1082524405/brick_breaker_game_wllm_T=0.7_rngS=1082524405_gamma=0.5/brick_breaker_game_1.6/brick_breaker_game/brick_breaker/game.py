"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_brick_collision, check_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 20,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(initial_score=0)
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        # Create 8 rows of bricks
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130), 
                         (238, 130, 238), (255, 192, 203)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game until the user quits.
        """
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit pygame
        pygame.quit()

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        self._ai_paddle_movement()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            print("Congratulations! You won!")
            self.running = False

    def _ai_paddle_movement(self) -> None:
        """Simple AI to move the paddle towards the ball."""
        # Move paddle towards ball's x position
        if self.ball.rect.centerx < self.paddle.rect.centerx:
            self.paddle.move('left', self.screen_width)
        elif self.ball.rect.centerx > self.paddle.rect.centerx:
            self.paddle.move('right', self.screen_width)

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        if self.ball.rect.bottom >= self.screen_height:
            # Reset ball position if it goes below screen
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height - 50
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
        
        # Ball and paddle collision
        if self.ball.rect.colliderect(self.paddle.rect):
            self.ball.bounce('vertical')
        
        # Ball and brick collisions
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)

    def _render(self) -> None:
        """Render all game entities to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()