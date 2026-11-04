"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, user input, and the interaction
    between the snake, food, and collision detection systems.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Game grid settings
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Game state
        self.game_over = False
        self.score = 0
        self.speed = initial_speed
        
        # Initialize game entities
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * segment_size,
                             self.grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input for snake direction changes.
        
        Handles keyboard input to control the snake's movement direction.
        Prevents 180-degree turns to avoid immediate self-collisions.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Check for valid key presses and update direction
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break
                
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption,
        and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
            # Increase speed slightly with each food eaten
            self.speed = min(self.speed + 1, 20)
            
        # Check for any collisions
        if self.collision.check_collision(self.snake, self.food):
            self.game_over = True
            
    def draw_game(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score information on the game window.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw food
        food_x, food_y = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        (food_x, food_y, self.segment_size, self.segment_size))
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           (segment[0], segment[1], self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow, handling input, updates,
        rendering, and game over conditions.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Draw everything
            self.draw_game()
            
            # Control game speed
            self.clock.tick(self.speed)
            
        # Clean up
        pygame.quit()
        
        # Return appropriate status
        if self.game_over:
            return "game_over"
        else:
            return "quit"