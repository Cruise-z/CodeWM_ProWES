"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall Snake game functionality.
    
    Manages the game loop, input handling, game state updates, and rendering.
    Coordinates between the snake, food, and collision detection components.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, fps: int = 10):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game window in pixels
            screen_height: The height of the game window in pixels
            segment_size: The size of each snake and food segment in pixels
            fps: The frames per second for the game loop
        """
        # Game window and display settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        
        # Game state variables
        self.running = False
        self.score = 0
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Processes snake movement, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Get current game elements positions
        snake_head = self.snake.head
        snake_segments = self.snake.get_all_segments()
        food_position = self.food.get_position()
        
        # Check for collisions
        collisions = self.collision.check_collision(
            snake_head=snake_head,
            snake_segments=snake_segments,
            food_position=food_position
        )
        
        # Handle collisions
        if collisions['boundary'] or collisions['self']:
            # Game over condition
            self.running = False
        elif collisions['food']:
            # Snake ate food - grow snake and generate new food
            self.snake.grow()
            self.score += 1
            self.food.generate_food(snake_segments)
    
    def render(self) -> None:
        """
        Render the current game state to the display.
        
        Draws the snake, food, and score on the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self.snake.get_all_segments():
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
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game state and continues running until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render the display
            self.render()
            
            # Control game speed
            self.clock.tick(self.fps)
        
        # Game ended - display final score
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("Game Over", True, (255, 255, 255))
        score_text = font.render(f"Final Score: {self.score}", True, (255, 255, 255))
        
        # Center text on screen
        game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 50))
        score_rect = score_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
        
        # Draw text
        self.screen.blit(game_over_text, game_over_rect)
        self.screen.blit(score_text, score_rect)
        pygame.display.flip()
        
        # Wait for a moment before quitting
        pygame.time.wait(3000)