"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self) -> None:
        """Initialize the game with default entities and state."""
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(400, 300, 5, -5)
        self.paddle = Paddle(360, 550)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """Run the main game loop."""
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move_left()
            if keys[pygame.K_RIGHT]:
                self.paddle.move_right()
            
            # Move the ball
            self.ball.move()
            
            # Check collisions
            # Wall collisions
            if self.ball.x <= 0 or self.ball.x >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y <= 0:
                self.ball.bounce(vertical=True)
            
            # Paddle collision
            if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
                self.ball.bounce(vertical=True)
            
            # Brick collisions
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if brick.exists and check_collision(self.ball.get_rect(), brick.get_rect()):
                    self.ball.bounce(vertical=True)
                    brick.destroy()
                    self.score.update(10)
            
            # Check if ball fell below paddle (loss condition)
            if self.ball.y > self.screen_height:
                # In a real implementation, this would trigger a loss
                pass
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.get_rect()
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        brick.get_rect()
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_value()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit pygame when done
        pygame.quit()
    
    def get_ball(self) -> Ball:
        """Get the game's ball instance.
        
        Returns:
            The Ball instance used in the game.
        """
        return self.ball
    
    def get_paddle(self) -> Paddle:
        """Get the game's paddle instance.
        
        Returns:
            The Paddle instance used in the game.
        """
        return self.paddle
    
    def get_bricks(self) -> list:
        """Get the list of bricks in the game.
        
        Returns:
            List of Brick instances.
        """
        return self.bricks
    
    def get_score(self) -> Score:
        """Get the game's score instance.
        
        Returns:
            The Score instance used in the game.
        """
        return self.score