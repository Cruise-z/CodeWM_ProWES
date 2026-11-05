"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen and grid parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(grid_width * segment_size // 2, 
                             grid_height * segment_size // 2),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        self.score = 0
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Processes pygame events to detect key presses and update the snake's
        direction accordingly.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP and self.snake.direction != (0, 1):
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN and self.snake.direction != (0, -1):
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT and self.snake.direction != (1, 0):
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT and self.snake.direction != (-1, 0):
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> str:
        """
        Update the game state including snake movement and collision checking.
        
        Returns:
            String indicating the result of the update ("running", "game_over")
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_result = self.collision.check_collision(self.snake, self.food)
        
        # Handle collision results
        if collision_result == "self" or collision_result == "boundary":
            return "game_over"
        elif collision_result == "food":
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
        return "running"
        
    def draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score onto the game window.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow including input handling,
        state updates, and rendering.
        
        Returns:
            String indicating final game status ("game_over")
        """
        self.running = True
        
        while self.running:
            # Handle input events
            self.handle_input()
            
            # Update game state
            result = self.update_game_state()
            if result == "game_over":
                self.running = False
                break
                
            # Render the game
            self.draw_game()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        return "game_over"