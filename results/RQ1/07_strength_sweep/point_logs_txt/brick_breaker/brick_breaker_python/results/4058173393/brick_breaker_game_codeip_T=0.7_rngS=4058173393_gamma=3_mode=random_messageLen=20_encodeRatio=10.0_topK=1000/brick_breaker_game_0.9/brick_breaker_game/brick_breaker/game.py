"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updates, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False
        
        # Initialize game components
        self._initialize_game_components()

    def _initialize_game_components(self) -> None:
        """Initialize all game components."""
        # Initialize ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Initialize paddle
        self.paddle = Paddle(
            x=(self.screen_width - 80) // 2,
            y=self.screen_height - 30
        )
        
        # Initialize bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                brick = Brick(x=x, y=y)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update game state including ball movement and collision detection."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Ball with walls
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True, vertical=False)
        if self.ball.y <= self.ball.radius:
            self.ball.bounce(horizontal=False, vertical=True)
            
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                self.score.increment_destroyed_bricks()
                break
                
        # Check win condition
        if self.score.is_win():
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """Render all game objects to the screen."""
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
        
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                screen, 
                (0, 255, 0), 
                self.paddle.rect
            )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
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