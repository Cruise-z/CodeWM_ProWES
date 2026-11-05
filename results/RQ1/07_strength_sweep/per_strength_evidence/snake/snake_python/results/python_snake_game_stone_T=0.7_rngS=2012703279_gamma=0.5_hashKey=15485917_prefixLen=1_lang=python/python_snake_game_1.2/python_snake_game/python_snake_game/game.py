"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game mechanics.
    
    This class manages the game loop, handles user input, updates game state,
    and determines game outcomes such as win/lose conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_size=(screen_width, screen_height),
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_size=(screen_width, screen_height),
            segment_size=segment_size
        )
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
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
                break  # Only process the first pressed directional key
                
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current snake positions
        snake_positions = self.snake.get_positions()
        
        # Check for collisions
        head_position = self.snake.head
        
        # Check wall collision
        if self.collision.check_wall_collision(head_position):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(snake_positions):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_position, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food(snake_positions)
            
    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_positions():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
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
            
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, creates the game window, and manages the game execution
        until the game is closed or game over occurs.
        """
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    # Restart game if space is pressed after game over
                    if self.game_over and event.key == pygame.K_SPACE:
                        self.restart_game()
                        
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
    def restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        self.snake.reset((self.screen_width // 2, self.screen_height // 2))
        self.food.generate_food(self.snake.get_positions())
        self.score = 0
        self.game_over = False