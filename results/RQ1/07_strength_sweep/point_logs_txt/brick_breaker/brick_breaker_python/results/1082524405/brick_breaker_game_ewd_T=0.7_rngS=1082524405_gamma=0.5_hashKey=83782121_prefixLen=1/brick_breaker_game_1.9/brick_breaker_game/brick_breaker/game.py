"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, updating and rendering
game entities while managing the overall game state.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and coordinates all game entities."""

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
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2, screen_height - 50)
        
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
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the window is closed or the game ends.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self.update()
            
            # Render everything
            self.draw()
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def update(self) -> None:
        """
        Update all game entities and handle game logic.
        
        Moves the ball, checks for collisions, updates the score,
        and handles win/lose conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle with keyboard input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
        
        # Ball collision with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process one collision per frame
        
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_game_won(self.bricks):
            self.running = False

    def draw(self) -> None:
        """
        Draw all game entities on the screen.
        
        Clears the screen and redraws the ball, paddle, bricks, and score.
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