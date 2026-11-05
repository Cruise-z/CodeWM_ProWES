"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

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
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = True

    def run(self) -> None:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game.
        """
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

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves entities, checks collisions, and updates score.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        self.paddle.move('left')  # Always move left for demo
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check collisions
        self._check_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win/lose conditions
        if self.score.is_win(len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False
        elif self.score.is_loss(self.ball.rect.y, self.screen_height):
            print("Game Over! Ball fell below screen.")
            self.running = False

    def _check_collisions(self) -> None:
        """
        Check for collisions between game entities.
        
        Handles ball-brick and ball-paddle collisions.
        """
        # Check ball-brick collisions
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle one collision per frame for simplicity
        
        # Check ball-paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Bounce ball off walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')

    def _render(self) -> None:
        """
        Render the game state to the screen.
        
        Clears the screen and draws all game entities.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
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