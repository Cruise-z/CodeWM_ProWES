"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        
        # Initialize game objects
        self._initialize_game_objects()
    
    def _initialize_game_objects(self) -> None:
        """Initialize all game objects with default values."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=(self.screen_width - 80) // 2,
            y=self.screen_height - 30,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks (5 rows of 10 bricks)
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=colors[row],
                    health=1
                )
                self.bricks.append(brick)
        
        # Create score tracker
        self.score = Score(initial_score=0)
    
    def run(self) -> None:
        """Run the main game loop."""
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
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()
    
    def _update(self) -> None:
        """Update game state including positions and collisions."""
        if self.game_over:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real game, this would be controlled by user input
        self._ai_paddle_movement()
        
        # Check collisions
        self._check_collisions()
        
        # Check win condition
        if self.score and self.score.is_win(len(self.bricks)):
            self.win = True
            self.game_over = True
        
        # Check loss condition (ball goes below paddle)
        if self.ball.y > self.screen_height:
            self.game_over = True
    
    def _ai_paddle_movement(self) -> None:
        """Simple AI for paddle movement (follows the ball)."""
        if self.ball and self.paddle:
            # Move paddle towards the ball's x position
            if self.ball.x < self.paddle.x + self.paddle.width / 2:
                self.paddle.move(-1)
            elif self.ball.x > self.paddle.x + self.paddle.width / 2:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            elif self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
    
    def _check_collisions(self) -> None:
        """Check for collisions between game objects."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                break  # Only process one collision per frame for simplicity
    
    def _render(self) -> None:
        """Render all game objects to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        if self.ball:
            pygame.draw.circle(
                self.screen,
                self.ball.color,
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
        
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                self.paddle.color,
                self.paddle.rect
            )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        if self.score:
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            font = pygame.font.Font(None, 72)
            if self.win:
                text = font.render("You Win!", True, (0, 255, 0))
            else:
                text = font.render("Game Over", True, (255, 0, 0))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
        
        # Update display
        pygame.display.flip()