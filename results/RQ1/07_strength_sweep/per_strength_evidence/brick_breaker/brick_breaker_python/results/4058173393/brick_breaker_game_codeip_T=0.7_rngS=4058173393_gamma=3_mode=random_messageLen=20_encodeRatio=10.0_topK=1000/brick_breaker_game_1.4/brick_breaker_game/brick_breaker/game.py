"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game state."""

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
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game components."""
        # Create game entities
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks (simple grid layout)
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height, (255, 0, 0))
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_input(self) -> None:
        """Handle user input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        
        if self.paddle:
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        if not self.ball or not self.paddle:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        if self.ball.rect.colliderect(self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                self.score.increment_destroyed()
                break
                
        # Check for win condition
        if self.score.is_win():
            self.running = False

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
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            if self.ball:
                pygame.draw.circle(screen, (255, 255, 255), 
                                 (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                                 self.ball.radius)
            
            # Draw paddle
            if self.paddle:
                pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
                
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()