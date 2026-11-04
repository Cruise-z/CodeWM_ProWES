"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import detect_collision, handle_ball_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()
        
    def _initialize_entities(self) -> None:
        """Initialize all game entities."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks.clear()
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Create score manager
        self.score = Score()
        
    def run(self) -> None:
        """Run the main game loop."""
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
                    
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle within bounds
            self.paddle.clamp_to_bounds(0, self.screen_width - self.paddle.width)
            
            # Move ball
            self.ball.move()
            
            # Handle wall collisions
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
                
            # Handle paddle collision
            if detect_collision(self.ball, self.paddle):
                handle_ball_collision(self.ball, self.paddle)
                
            # Handle brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed() and detect_collision(self.ball, brick):
                    brick.destroy()
                    handle_ball_collision(self.ball, brick)
                    break  # Only handle one collision per frame
                    
            # Update score
            if self.score:
                self.score.update(self.bricks)
                
            # Check for win condition
            if self.score and self.score.is_game_won(len(self.bricks)):
                self.running = False
                
            # Check if ball is lost
            if self.ball.y > self.screen_height:
                # Reset ball position
                self.ball.reset_position(self.screen_width // 2, self.screen_height - 50)
                # Reset paddle position
                self.paddle.reset_position(self.screen_width // 2 - 40, self.screen_height - 20)
                
            # Drawing
            screen.fill((0, 0, 0))  # Black background
            
            # Draw ball
            pygame.draw.circle(screen, self.ball.color, 
                             (int(self.ball.x), int(self.ball.y)), self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, self.paddle.color, self.paddle.get_rect())
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(screen, brick.color, brick.get_rect())
                    
            # Draw score
            if self.score:
                font = pygame.font.Font(None, 36)
                score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
                screen.blit(score_text, (10, 10))
                
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()