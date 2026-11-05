"""Orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False

    def initialize_game_objects(self) -> None:
        """Initialize all game objects including ball, paddle, bricks, and score."""
        # Initialize ball
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Initialize paddle
        paddle_x = (self.screen_width - 100) // 2
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Initialize bricks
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
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()

    def setup_display(self) -> None:
        """Set up the Pygame display and clock."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def handle_events(self) -> None:
        """Handle Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        if not self.ball or not self.paddle:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Handle paddle collision
        if (self.ball.y + self.ball.radius >= self.paddle.y and
                self.ball.x >= self.paddle.x and
                self.ball.x <= self.paddle.x + self.paddle.width):
            collision_side = handle_ball_paddle_collision(
                (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius, 
                 self.ball.radius * 2, self.ball.radius * 2),
                (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
            )
            self.ball.bounce(collision_side)
            
        # Handle brick collisions
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            if check_collision(
                (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius,
                 self.ball.radius * 2, self.ball.radius * 2),
                (brick.x, brick.y, brick.width, brick.height)
            ):
                collision_side = handle_ball_brick_collision(
                    (self.ball.x - self.ball.radius, self.ball.y - self.ball.radius,
                     self.ball.radius * 2, self.ball.radius * 2),
                    (brick.x, brick.y, brick.width, brick.height)
                )
                self.ball.bounce(collision_side)
                brick.destroy()
                break  # Only process one collision per frame
                
        # Update score
        if self.score:
            self.score.update(self.bricks)
            
        # Check win condition
        if self.score and self.score.is_win(len(self.bricks)):
            self.running = False

    def draw_game_objects(self) -> None:
        """Draw all game objects on the screen."""
        if not self.screen:
            return
            
        # Fill background
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                int(self.ball.radius)
            )
            
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen, 
                (255, 255, 255), 
                (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
            )
            
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    (brick.x, brick.y, brick.width, brick.height)
                )
                
        # Draw score
        if self.score:
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A message indicating the game has finished.
        """
        self.setup_display()
        self.initialize_game_objects()
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update_game_state()
            self.draw_game_objects()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()
        return "Game finished"