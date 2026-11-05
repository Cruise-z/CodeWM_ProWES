"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between game entities like Snake, Food, and Collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game loop, input handling, rendering, and
    coordination between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the Game with default settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            initial_snake_position: Starting position of the snake (x, y)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.initial_snake_position = initial_snake_position
        
        # Initialize game entities
        self.snake = Snake(initial_snake_position)
        self.food = Food()
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Setup pygame
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Check for directional key presses
        for key, direction in direction_map.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break  # Only process the first pressed direction
                
    def update(self) -> None:
        """
        Update game state for one frame.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collisions = Collision.check_all_collisions(
            self.snake, 
            self.food, 
            self.screen_width, 
            self.screen_height
        )
        
        # Handle food collision
        if collisions['food']:
            self.snake.grow()
            self.score += 10
            self.food.mark_as_eaten()
            
        # Generate new food if needed
        if self.food.is_eaten():
            self.food.generate_food(
                self.screen_width, 
                self.screen_height, 
                self.snake.segments
            )
            
        # Handle boundary and self collision
        if collisions['boundary'] or collisions['self']:
            self.game_over = True
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
            
        # Draw food
        if not self.food.is_eaten():
            pygame.draw.rect(
                self.screen, 
                (255, 0, 0),  # Red color
                pygame.Rect(self.food.position[0], self.food.position[1], 20, 20)
            )
            
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to restart or ESC to quit", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Update display
        pygame.display.flip()
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset(self.initial_snake_position)
        self.food = Food()
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including input processing,
        updating game state, rendering, and managing the frame rate.
        """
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
                        self.reset_game()
                        
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()