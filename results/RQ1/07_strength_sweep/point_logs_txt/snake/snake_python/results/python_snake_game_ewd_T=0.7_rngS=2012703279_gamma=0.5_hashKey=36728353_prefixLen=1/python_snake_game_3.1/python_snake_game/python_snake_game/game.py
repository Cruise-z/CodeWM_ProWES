"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the game loop,
input processing, and coordination between game entities.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, processes user input,
    updates game entities, and handles game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake and food segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game entities
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize pygame display
        pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
        # Game speed (frames per second)
        self.fps = 10

    def handle_input(self) -> None:
        """
        Process user input for changing snake direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on key press
        for key, direction in direction_map.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break

    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move((self.screen_width, self.screen_height))
        
        # Check for food collision
        if Collision.check_food_collision(
                self.snake.head, 
                self.food.position, 
                self.segment_size):
            # Grow snake and consume food
            self.snake.grow()
            self.food.consume()
            self.score += 10
            
        # Generate new food if needed
        if self.food.is_eaten():
            self.food.generate_food(
                (self.screen_width, self.screen_height),
                self.snake.segments)
        
        # Check for self collision
        if Collision.check_self_collision(self.snake.segments):
            self.game_over = True
            
        # Check for boundary collision (optional - could be removed for wrap-around)
        if Collision.check_boundary_collision(
                self.snake.head,
                (self.screen_width, self.screen_height),
                self.segment_size):
            self.game_over = True

    def render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self.food.position[0], self.food.position[1], 
                       self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            screen.blit(game_over_text, text_rect)
            
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to restart or ESC to quit", True, (255, 255, 255))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
            screen.blit(restart_text, restart_rect)

    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                    elif event.key == pygame.K_r and self.game_over:
                        # Restart game
                        self.__init__(self.screen_width, self.screen_height, self.segment_size)
            
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render(screen)
            
            # Control game speed
            self.clock.tick(self.fps)
            
            # Update display
            pygame.display.flip()
        
        pygame.quit()